package esperanza.ame.energy;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("arcane_martial_engineering")
@PrefixGameTestTemplate(false)
public final class IndividualEnergyGameTests {
    @GameTest(template = "empty", templateNamespace = "arcane_martial_engineering")
    public static void independentEntities(GameTestHelper helper) {
        var first = helper.spawn(EntityType.PIG, new BlockPos(1, 1, 1));
        var second = helper.spawn(EntityType.PIG, new BlockPos(3, 1, 3));
        var energy = new IndividualEnergy(100, 200);
        helper.assertTrue(energy.mana().insert(150) == 100, "Mana capacity not enforced");
        helper.assertTrue(energy.aura().insert(70) == 70, "Aura insertion failed");
        IndividualEnergyData.save(first, energy);
        IndividualEnergyData.save(second, new IndividualEnergy(100, 200));
        helper.assertTrue(IndividualEnergyData.load(first).mana().stored() == 100, "First entity lost Mana");
        helper.assertTrue(IndividualEnergyData.load(first).aura().stored() == 70, "First entity lost Aura");
        helper.assertTrue(IndividualEnergyData.load(second).mana().stored() == 0 &&
            IndividualEnergyData.load(second).aura().stored() == 0, "Energy leaked between entities");
        helper.succeed();
    }

    @GameTest(template = "empty", templateNamespace = "arcane_martial_engineering")
    public static void entityPersistence(GameTestHelper helper) {
        var first = helper.spawn(EntityType.PIG, new BlockPos(1, 1, 1));
        var energy = new IndividualEnergy(100, 200);
        energy.mana().insert(31);
        energy.aura().insert(72);
        IndividualEnergyData.save(first, energy);
        var tag = first.saveWithoutId(new CompoundTag());
        var restored = EntityType.PIG.create(helper.getLevel());
        helper.assertTrue(restored != null, "Could not create restored entity");
        restored.load(tag);
        helper.assertTrue(restored.hasData(IndividualEnergyData.ENERGY.get()), "Attachment missing after NBT load");
        var result = IndividualEnergyData.load(restored);
        helper.assertTrue(result.mana().capacity() == 100 && result.aura().capacity() == 200 &&
            result.mana().stored() == 31 && result.aura().stored() == 72, "NBT round trip lost energy");
        helper.succeed();
    }
}
