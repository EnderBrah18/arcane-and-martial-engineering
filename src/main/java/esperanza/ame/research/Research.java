package esperanza.ame.research;

import com.mojang.serialization.Codec;
import esperanza.ame.ArcaneMartialEngineering;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public final class Research {
    private static final String MOD_ID = ArcaneMartialEngineering.MOD_ID;
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
        DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MOD_ID);

    private static final int FIRST_JOURNAL_RECEIVED = 1 << 8;
    private static final int INITIAL_CHAPTERS = JournalChapter.AWAKENING.addTo(0);
    private static final java.util.function.Supplier<AttachmentType<Integer>> PROGRESS =
        ATTACHMENTS.register("research_progress", () -> AttachmentType.builder(() -> INITIAL_CHAPTERS)
            .serialize(Codec.INT).copyOnDeath().build());

    private static final Map<JournalChapter, DeferredItem<Item>> PAGES = new EnumMap<>(JournalChapter.class);
    private static final DeferredItem<FieldJournal> JOURNAL =
        ITEMS.register("field_journal", () -> new FieldJournal(new Item.Properties().stacksTo(1)));

    static {
        var desk = BLOCKS.register("research_desk", () ->
            new ResearchDesk(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF)));
        ITEMS.registerSimpleBlockItem("research_desk", desk);
        for (var chapter : JournalChapter.values()) {
            if (chapter == JournalChapter.AWAKENING) continue;
            PAGES.put(chapter, ITEMS.registerSimpleItem("field_page_" + chapter.id()));
        }
    }

    private static Consumer<OpenJournal> clientReceiver = packet -> {};

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ATTACHMENTS.register(bus);
        bus.addListener(Research::registerPayloads);
    }

    public static void setClientReceiver(Consumer<OpenJournal> receiver) {
        clientReceiver = receiver;
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(OpenJournal.TYPE, OpenJournal.CODEC,
            (packet, context) -> clientReceiver.accept(packet));
    }

    static int progress(ServerPlayer player) {
        return player.getData(PROGRESS);
    }

    static boolean incorporate(ServerPlayer player, JournalChapter chapter, ItemStack item) {
        int progress = progress(player);
        if (chapter.isIn(progress)) return false;
        player.setData(PROGRESS, chapter.addTo(progress));
        item.consume(1, player);
        return true;
    }

    private static void open(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, new OpenJournal(player.getData(PROGRESS)));
    }

    public record OpenJournal(int chapters) implements CustomPacketPayload {
        public static final Type<OpenJournal> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MOD_ID, "open_field_journal"));
        public static final StreamCodec<FriendlyByteBuf, OpenJournal> CODEC = StreamCodec.of(
            (buf, packet) -> buf.writeVarInt(packet.chapters()), buf -> new OpenJournal(buf.readVarInt()));

        @Override public Type<OpenJournal> type() { return TYPE; }
    }

    private static final class FieldJournal extends Item {
        private FieldJournal(Properties properties) {
            super(properties);
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            if (player instanceof ServerPlayer serverPlayer) open(serverPlayer);
            return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide);
        }
    }

    private static final class ResearchDesk extends Block {
        private ResearchDesk(Properties properties) {
            super(properties);
        }

        @Override
        protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                                   BlockHitResult hit) {
            if (player instanceof ServerPlayer serverPlayer) {
                int progress = player.getData(PROGRESS);
                if ((progress & FIRST_JOURNAL_RECEIVED) == 0) {
                    if (!player.getInventory().contains(new ItemStack(JOURNAL.get()))) {
                        ItemStack journal = new ItemStack(JOURNAL.get());
                        if (!player.addItem(journal)) player.drop(journal, false);
                    }
                    player.setData(PROGRESS, progress | FIRST_JOURNAL_RECEIVED);
                }
                open(serverPlayer);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        @Override
        protected ItemInteractionResult useItemOn(ItemStack item, BlockState state, Level level, BlockPos pos,
                                                  Player player, InteractionHand hand, BlockHitResult hit) {
            for (var entry : PAGES.entrySet()) {
                if (!item.is(entry.getValue().get())) continue;
                if (player instanceof ServerPlayer serverPlayer) {
                    if (incorporate(serverPlayer, entry.getKey(), item)) {
                        open(serverPlayer);
                    } else {
                        player.displayClientMessage(Component.translatable("ame.journal.already_added"), true);
                    }
                }
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
    }

    private Research() {}
}
