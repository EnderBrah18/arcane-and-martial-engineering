package esperanza.ame.client;

import com.mojang.blaze3d.platform.InputConstants;
import esperanza.ame.ArcaneMartialEngineering;
import esperanza.ame.individual.CreationNetwork;
import esperanza.ame.research.Research;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@Mod(value = ArcaneMartialEngineering.MOD_ID, dist = Dist.CLIENT)
public final class IndividualClient {
    private CreationNetwork.Reply pendingReply;
    private final KeyMapping sheet = new KeyMapping("key.ame.individual", InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_I, "key.categories.ame");

    public IndividualClient(IEventBus bus) {
        bus.addListener(this::registerKeys);
        NeoForge.EVENT_BUS.addListener(this::onTick);
        CreationNetwork.setClientReceiver(this::receive);
        Research.setClientReceiver(packet -> Minecraft.getInstance().setScreen(new FieldJournalScreen(packet.chapters())));
    }

    private void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(sheet);
    }

    private void onTick(ClientTickEvent.Post event) {
        var minecraft = Minecraft.getInstance();
        if (minecraft.getConnection() == null) {
            pendingReply = null;
            return;
        }
        if (minecraft.player == null || minecraft.screen instanceof ReceivingLevelScreen) return;
        if (pendingReply != null) {
            var reply = pendingReply;
            pendingReply = null;
            show(reply, minecraft);
        }
        if (sheet.consumeClick() && minecraft.screen == null) {
            PacketDistributor.sendToServer(new CreationNetwork.RequestSheet());
        }
    }

    private void receive(CreationNetwork.Reply reply) {
        pendingReply = reply;
    }

    private void show(CreationNetwork.Reply reply, Minecraft minecraft) {
        if (reply.sheet().isPresent()) {
            minecraft.setScreen(new IndividualSheetScreen(reply.sheet().orElseThrow()));
        } else if (minecraft.screen instanceof CreationScreen screen) {
            screen.resume(reply.invalid());
        } else {
            minecraft.setScreen(new CreationScreen());
        }
    }
}
