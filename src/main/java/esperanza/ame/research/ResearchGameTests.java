package esperanza.ame.research;

import com.mojang.authlib.GameProfile;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

@GameTestHolder("arcane_martial_engineering")
@PrefixGameTestTemplate(false)
public final class ResearchGameTests {
    @GameTest(template = "empty", templateNamespace = "arcane_martial_engineering")
    public static void journalProgressPersistsAndDuplicatePageIsRetained(GameTestHelper helper) {
        var level = helper.getLevel();
        var account = new GameProfile(UUID.randomUUID(), "Researcher");
        var player = new ServerPlayer(level.getServer(), level, account, ClientInformation.createDefault());
        var page = new ItemStack(Items.PAPER, 2);

        helper.assertTrue(JournalChapter.AWAKENING.isIn(Research.progress(player)), "Missing introductory chapter");
        helper.assertTrue(Research.incorporate(player, JournalChapter.ENERGY, page), "Page was not incorporated");
        helper.assertTrue(page.getCount() == 1, "Incorporation should consume exactly one page");
        helper.assertTrue(!Research.incorporate(player, JournalChapter.ENERGY, page), "Duplicate incorporation succeeded");
        helper.assertTrue(page.getCount() == 1, "Duplicate page was consumed");

        var restored = new ServerPlayer(level.getServer(), level, account, ClientInformation.createDefault());
        restored.load(player.saveWithoutId(new CompoundTag()));
        helper.assertTrue(JournalChapter.ENERGY.isIn(Research.progress(restored)), "Research progress did not persist");
        var respawn = new ServerPlayer(level.getServer(), level, account, ClientInformation.createDefault());
        respawn.restoreFrom(player, false);
        helper.assertTrue(JournalChapter.ENERGY.isIn(Research.progress(respawn)), "Research progress was lost on death");
        helper.succeed();
    }
}
