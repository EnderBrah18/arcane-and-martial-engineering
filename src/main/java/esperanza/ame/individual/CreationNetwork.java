package esperanza.ame.individual;

import esperanza.ame.ArcaneMartialEngineering;
import esperanza.ame.energy.IndividualEnergyData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

public final class CreationNetwork {
    private static final int MAX_ID = 64;
    private static Consumer<Reply> clientReceiver = reply -> {};

    public static void setClientReceiver(Consumer<Reply> receiver) {
        clientReceiver = receiver;
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(Submit.TYPE, Submit.CODEC, (packet, context) -> {
            if (context.player() instanceof ServerPlayer player && player.isAlive()) submit(player, packet);
        });
        registrar.playToServer(RequestSheet.TYPE, RequestSheet.CODEC, (packet, context) -> {
            if (context.player() instanceof ServerPlayer player && player.isAlive()) showSheet(player);
        });
        registrar.playToClient(Reply.TYPE, Reply.CODEC, (packet, context) -> clientReceiver.accept(packet));
    }

    static void prompt(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, new Reply(false, Optional.empty()));
    }

    private static void submit(ServerPlayer player, Submit packet) {
        if (!IndividualProfileData.load(player).created()) {
            try {
                IndividualProfileData.create(player, CreationMode.parse(packet.mode()), packet.race(),
                    packet.constitution(), packet.talent(), ThreadLocalRandom.current());
            } catch (IllegalArgumentException exception) {
                PacketDistributor.sendToPlayer(player, new Reply(true, Optional.empty()));
                return;
            }
        }
        showSheet(player);
    }

    private static void showSheet(ServerPlayer player) {
        var profile = IndividualProfileData.load(player);
        if (!profile.created()) {
            prompt(player);
            return;
        }
        var sheet = IndividualSheet.from(profile, IndividualEnergyData.load(player));
        PacketDistributor.sendToPlayer(player, new Reply(false, Optional.of(sheet)));
    }

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> type(String path) {
        return new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(ArcaneMartialEngineering.MOD_ID, path));
    }

    public record Submit(String mode, String race, String constitution, String talent) implements CustomPacketPayload {
        public static final Type<Submit> TYPE = CreationNetwork.type("create_individual");
        public static final StreamCodec<FriendlyByteBuf, Submit> CODEC = StreamCodec.of(
            (buf, packet) -> {
                buf.writeUtf(packet.mode(), MAX_ID);
                buf.writeUtf(packet.race(), MAX_ID);
                buf.writeUtf(packet.constitution(), MAX_ID);
                buf.writeUtf(packet.talent(), MAX_ID);
            },
            buf -> new Submit(buf.readUtf(MAX_ID), buf.readUtf(MAX_ID), buf.readUtf(MAX_ID), buf.readUtf(MAX_ID)));
        @Override public Type<Submit> type() { return TYPE; }
    }

    public record RequestSheet() implements CustomPacketPayload {
        public static final Type<RequestSheet> TYPE = CreationNetwork.type("request_individual");
        public static final StreamCodec<FriendlyByteBuf, RequestSheet> CODEC = StreamCodec.unit(new RequestSheet());
        @Override public Type<RequestSheet> type() { return TYPE; }
    }

    public record Reply(boolean invalid, Optional<IndividualSheet> sheet) implements CustomPacketPayload {
        public static final Type<Reply> TYPE = CreationNetwork.type("individual_reply");
        public static final StreamCodec<FriendlyByteBuf, Reply> CODEC = StreamCodec.of(
            (buf, packet) -> {
                buf.writeBoolean(packet.invalid());
                buf.writeBoolean(packet.sheet().isPresent());
                packet.sheet().ifPresent(sheet -> writeSheet(buf, sheet));
            },
            buf -> new Reply(buf.readBoolean(), buf.readBoolean() ? Optional.of(readSheet(buf)) : Optional.empty()));
        @Override public Type<Reply> type() { return TYPE; }
    }

    private static void writeSheet(FriendlyByteBuf buf, IndividualSheet sheet) {
        buf.writeUtf(sheet.id(), MAX_ID);
        buf.writeUtf(sheet.name(), MAX_ID);
        buf.writeUtf(sheet.mode(), MAX_ID);
        buf.writeUtf(sheet.race(), MAX_ID);
        buf.writeUtf(sheet.lineage(), MAX_ID);
        buf.writeUtf(sheet.constitution(), MAX_ID);
        buf.writeUtf(sheet.talent(), MAX_ID);
        buf.writeVarInt(sheet.conditions().size());
        for (String condition : sheet.conditions()) buf.writeUtf(condition, MAX_ID);
        buf.writeVarLong(sheet.mana());
        buf.writeVarLong(sheet.manaCapacity());
        buf.writeVarLong(sheet.aura());
        buf.writeVarLong(sheet.auraCapacity());
    }

    private static IndividualSheet readSheet(FriendlyByteBuf buf) {
        String id = buf.readUtf(MAX_ID);
        String name = buf.readUtf(MAX_ID);
        String mode = buf.readUtf(MAX_ID);
        String race = buf.readUtf(MAX_ID);
        String lineage = buf.readUtf(MAX_ID);
        String constitution = buf.readUtf(MAX_ID);
        String talent = buf.readUtf(MAX_ID);
        int count = buf.readVarInt();
        if (count < 0 || count > 64) throw new IllegalArgumentException("Invalid condition count");
        var conditions = new ArrayList<String>(count);
        for (int i = 0; i < count; i++) conditions.add(buf.readUtf(MAX_ID));
        return new IndividualSheet(id, name, mode, race, lineage, constitution, talent, conditions,
            buf.readVarLong(), buf.readVarLong(), buf.readVarLong(), buf.readVarLong());
    }

    private CreationNetwork() {}
}
