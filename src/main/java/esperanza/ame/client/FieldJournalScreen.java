package esperanza.ame.client;

import esperanza.ame.ArcaneMartialEngineering;
import esperanza.ame.research.JournalChapter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

final class FieldJournalScreen extends Screen {
    private enum View { COVER, INDEX, CHAPTER }

    private static final ResourceLocation COVER = texture("journal_cover");
    private static final ResourceLocation PAPER = texture("journal_paper");
    private static final int INK = 0xFF402715;
    private final int chapters;
    private View view = View.COVER;
    private JournalChapter chapter;
    private int left, top, bookWidth, bookHeight;

    FieldJournalScreen(int chapters) {
        super(Component.translatable("item.arcane_martial_engineering.field_journal"));
        this.chapters = chapters;
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(ArcaneMartialEngineering.MOD_ID, "textures/gui/" + name + ".png");
    }

    @Override
    protected void init() {
        bookWidth = Math.min(width - 10, Math.min(520, (height - 8) * 3 / 2));
        bookHeight = bookWidth * 2 / 3;
        left = (width - bookWidth) / 2;
        top = (height - bookHeight) / 2;
        if (view == View.COVER) {
            var link = addRenderableWidget(new JournalLink(coverLeft(), coverTop(), coverWidth(), coverHeight(),
                Component.translatable("ame.journal.open"), false, () -> show(View.INDEX)));
            link.setTooltip(net.minecraft.client.gui.components.Tooltip.create(Component.translatable("ame.journal.open")));
            return;
        }

        boolean index = view == View.INDEX;
        addRenderableWidget(new JournalLink(left + bookWidth / 18, top + bookHeight - bookHeight / 11 - 18, 26, 21,
            Component.translatable(index ? "ame.journal.cover" : "ame.journal.index"), true,
            () -> show(index ? View.COVER : View.INDEX)));
        if (!index) return;

        JournalChapter[] entries = JournalChapter.values();
        int cardWidth = bookWidth / 2 - 34;
        int cardHeight = Math.max(21, bookHeight / 8);
        int firstY = top + bookHeight / 3;
        for (int i = 0; i < entries.length; i++) {
            var candidate = entries[i];
            int x = left + 17 + (i / 3) * (bookWidth / 2);
            int y = firstY + (i % 3) * (cardHeight + 6);
            var button = addRenderableWidget(new AmeButton(x, y, cardWidth, cardHeight,
                name(candidate), true, false, ignored -> {
                    chapter = candidate;
                    show(View.CHAPTER);
                }));
            if (!candidate.isIn(chapters)) {
                button.setTooltip(net.minecraft.client.gui.components.Tooltip.create(
                    Component.translatable("ame.journal.undiscovered")));
            }
        }
    }

    private int coverWidth() { return bookHeight * 12 / 17; }
    private int coverHeight() { return bookHeight; }
    private int coverLeft() { return (width - coverWidth()) / 2; }
    private int coverTop() { return (height - coverHeight()) / 2; }

    private void show(View next) {
        view = next;
        rebuildWidgets();
    }

    private static Component name(JournalChapter chapter) {
        return Component.translatable("ame.journal.chapter." + chapter.id());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xC01B1714);
        if (view == View.COVER) {
            graphics.blit(COVER, coverLeft(), coverTop(), coverWidth(), coverHeight(),
                138F, 8F, 142, 189, 418, 235);
            if (!minecraft.getLanguageManager().getSelected().equals("pt_br")) {
                graphics.blit(COVER, coverLeft() + coverWidth() / 4, coverTop() + coverHeight() * 12 / 100,
                    coverWidth() * 60 / 100, coverHeight() * 19 / 100, 173F, 128F, 43, 23, 418, 235);
                graphics.drawWordWrap(font, title,
                    coverLeft() + coverWidth() * 30 / 100, coverTop() + coverHeight() / 6, coverWidth() / 2, 0xFFFFDDA1);
            }
        } else {
            graphics.blit(PAPER, left, top, bookWidth, bookHeight, 0F, 0F, 384, 256, 384, 256);
            // Replace the mockup's ruled margin with an adjacent strip of blank parchment.
            graphics.blit(PAPER, left + bookWidth * 209 / 1536, top + bookHeight * 95 / 1024,
                Math.max(2, bookWidth * 15 / 1536), bookHeight * 814 / 1024, 61F, 24F, 4, 203, 384, 256);
            graphics.pose().pushPose();
            int headerCenter = left + bookWidth / 4;
            graphics.pose().translate(headerCenter, top + bookHeight / 7F, 0);
            graphics.pose().scale(1.6F, 1.6F, 1F);
            Component heading = view == View.INDEX ? Component.translatable("ame.journal.index") : name(chapter);
            graphics.drawString(font, heading, -(font.width(heading) / 2), 0, INK, false);
            graphics.pose().popPose();

            if (view == View.CHAPTER) {
                Component body = Component.translatable(chapter.isIn(chapters) ?
                    "ame.journal.text." + chapter.id() : "ame.journal.undiscovered");
                graphics.drawWordWrap(font, body, left + bookWidth / 2 + 14, top + bookHeight / 5, bookWidth / 2 - 27, INK);
            }
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        if (view == View.INDEX && bookWidth >= 390) renderChapterIcons(graphics);
    }

    private void renderChapterIcons(GuiGraphics graphics) {
        JournalChapter[] entries = JournalChapter.values();
        int cardWidth = bookWidth / 2 - 34;
        int cardHeight = Math.max(21, bookHeight / 8);
        for (int i = 0; i < entries.length; i++) {
            var icon = switch (entries[i]) {
                case AWAKENING -> Items.TORCH;
                case ENERGY -> Items.AMETHYST_SHARD;
                case ORES -> Items.RAW_IRON;
                case BIOMES -> Items.COMPASS;
                case FAUNA -> Items.FEATHER;
                case FLORA -> Items.WHEAT_SEEDS;
            };
            int x = left + 17 + (i / 3) * (bookWidth / 2);
            int y = top + bookHeight / 3 + (i % 3) * (cardHeight + 6);
            graphics.renderItem(new ItemStack(icon), x + 5, y + (cardHeight - 16) / 2);
            graphics.drawString(font, ">", x + cardWidth - 12, y + (cardHeight - 8) / 2, INK, false);
        }
    }

    @Override
    public void onClose() {
        if (view == View.CHAPTER) show(View.INDEX);
        else super.onClose();
    }

    @Override public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {}
    @Override public boolean isPauseScreen() { return false; }

    private final class JournalLink extends AbstractButton {
        private final boolean arrow;
        private final Runnable action;

        private JournalLink(int x, int y, int width, int height, Component message, boolean arrow, Runnable action) {
            super(x, y, width, height, message);
            this.arrow = arrow;
            this.action = action;
        }

        @Override public void onPress() { action.run(); }

        @Override
        protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            if (!arrow) return;
            int x = getX() + 2;
            int y = getY() + 3;
            int gold = isHoveredOrFocused() ? 0xFFFFD788 : 0xFFE0A34F;
            for (int row = 0; row < 15; row++) {
                int inset = Math.abs(7 - row);
                int end = row >= 4 && row <= 10 ? 21 : 10;
                graphics.fill(x + inset, y + row, x + end, y + row + 1, 0xFF402715);
                if (row > 0 && row < 14) {
                    int insideEnd = row >= 5 && row <= 9 ? 20 : 9;
                    graphics.fill(x + inset + 2, y + row, x + insideEnd, y + row + 1, gold);
                }
            }
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) {
            defaultButtonNarrationText(output);
        }
    }
}
