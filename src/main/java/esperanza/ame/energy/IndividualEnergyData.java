package esperanza.ame.energy;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import esperanza.energy.EnergyFramework.Snapshot;
import esperanza.energy.neoforge.EnergyData;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

public final class IndividualEnergyData {
    public record Saved(long manaCapacity, long auraCapacity, Snapshot mana, Snapshot aura) {
        public Saved {
            if (manaCapacity < 0 || auraCapacity < 0 ||
                !AmeEnergyTypes.MANA_ID.equals(mana.typeId()) ||
                !AmeEnergyTypes.AURA_ID.equals(aura.typeId()) ||
                mana.stored() > manaCapacity || aura.stored() > auraCapacity) {
                throw new IllegalArgumentException("Invalid individual energy data");
            }
        }

        public IndividualEnergy open() {
            var energy = new IndividualEnergy(manaCapacity, auraCapacity);
            energy.restore(new IndividualEnergy.State(mana, aura));
            return energy;
        }

        public static Saved from(IndividualEnergy energy) {
            return new Saved(energy.mana().capacity(), energy.aura().capacity(),
                energy.mana().snapshot(), energy.aura().snapshot());
        }
    }

    private record Raw(int version, long manaCapacity, long auraCapacity, Snapshot mana, Snapshot aura) {}
    private static final Codec<Raw> RAW = RecordCodecBuilder.create(i -> i.group(
        Codec.INT.fieldOf("version").forGetter(Raw::version),
        Codec.LONG.fieldOf("mana_capacity").forGetter(Raw::manaCapacity),
        Codec.LONG.fieldOf("aura_capacity").forGetter(Raw::auraCapacity),
        EnergyData.SNAPSHOT.fieldOf("mana").forGetter(Raw::mana),
        EnergyData.SNAPSHOT.fieldOf("aura").forGetter(Raw::aura)
    ).apply(i, Raw::new));

    public static final Codec<Saved> CODEC = RAW.comapFlatMap(raw -> {
        if (raw.version() != 1) return DataResult.error(() -> "Unsupported energy data version");
        try {
            return DataResult.success(new Saved(raw.manaCapacity(), raw.auraCapacity(), raw.mana(), raw.aura()));
        } catch (IllegalArgumentException ex) {
            return DataResult.error(ex::getMessage);
        }
    }, saved -> new Raw(1, saved.manaCapacity(), saved.auraCapacity(), saved.mana(), saved.aura()));

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
        DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, "arcane_martial_engineering");

    public static final Supplier<AttachmentType<Saved>> ENERGY = ATTACHMENTS.register("individual_energy", () ->
        AttachmentType.builder(() -> new Saved(0, 0, new Snapshot(AmeEnergyTypes.MANA_ID, 0),
            new Snapshot(AmeEnergyTypes.AURA_ID, 0))).serialize(CODEC).build());

    public static void register(IEventBus bus) { ATTACHMENTS.register(bus); }

    public static IndividualEnergy load(LivingEntity entity) {
        requireServer(entity);
        return entity.getData(ENERGY.get()).open();
    }

    public static void save(LivingEntity entity, IndividualEnergy energy) {
        requireServer(entity);
        entity.setData(ENERGY.get(), Saved.from(energy));
    }

    private static void requireServer(LivingEntity entity) {
        if (entity.level().isClientSide) throw new IllegalStateException("Server-side energy access required");
    }

    private IndividualEnergyData() {}
}
