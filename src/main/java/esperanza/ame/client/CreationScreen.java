package esperanza.ame.client;

import esperanza.ame.ArcaneMartialEngineering;
import esperanza.ame.individual.CreationCatalog;
import esperanza.ame.individual.CreationMode;
import esperanza.ame.individual.CreationNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;
import java.util.function.Consumer;

final class CreationScreen extends Screen {
    private static final ResourceLocation FRAME = ResourceLocation.fromNamespaceAndPath(
        ArcaneMartialEngineering.MOD_ID, "textures/gui/creation_frame.png");
    private static final int TEXT = 0xFFF8E5C1;

    private CreationMode mode = CreationMode.FREE;
    private String race = "human";
    private String constitution = "balanced";
    private String talent = "none";
    private boolean confirming;
    private boolean waiting;
    private boolean invalid;

    private int left, top, panelWidth, panelHeight, sidebarWidth, detailLeft, detailWidth, footer;

    CreationScreen() {
        super(Component.translatable("ame.creation.title"));
    }

    @Override
    protected void init() {
        panelWidth = Math.min(width, 540);
        panelHeight = Math.min(height, 302);
        left = (width - panelWidth) / 2;
        top = (height - panelHeight) / 2;
        sidebarWidth = Math.max(93, panelWidth * 19 / 100);
        detailWidth = Math.max(114, panelWidth * 31 / 100);
        detailLeft = left + panelWidth - detailWidth - 7;
        footer = top + panelHeight - 28;
        if (waiting) return;
        for (var candidate : CreationMode.values()) {
            var button = addRenderableWidget(new AmeButton(left + 8, top + 38 + candidate.ordinal() * 23,
                sidebarWidth - 10, 19, label(candidate), false, mode == candidate, ignored -> {
                    mode = candidate;
                    confirming = false;
                    invalid = false;
                    rebuildWidgets();
                }));
            button.active = !confirming;
        }
        if (!confirming && mode == CreationMode.CUSTOM) {
            selector(0, "race", race, CreationCatalog.RACES, value -> race = value);
            selector(1, "constitution", constitution, CreationCatalog.CONSTITUTIONS, value -> constitution = value);
            selector(2, "talent", talent, CreationCatalog.TALENTS, value -> talent = value);
        }

        int buttonWidth = Math.min(120, (panelWidth - 36) / 2);
        int center = left + panelWidth / 2;
        addRenderableWidget(new AmeButton(center - buttonWidth - 4, footer, buttonWidth, 19,
            Component.translatable("gui.back"), false, false, ignored -> {
                if (confirming) {
                    confirming = false;
                    rebuildWidgets();
                } else onClose();
            }));
        addRenderableWidget(new AmeButton(center + 4, footer, buttonWidth, 19,
            Component.translatable(confirming ? "ame.creation.confirm" : "ame.creation.review"),
            false, false, ignored -> {
                if (confirming) submit();
                else {
                    confirming = true;
                    invalid = false;
                    rebuildWidgets();
                }
            }));
    }

    private void selector(int row, String field, String current, List<String> choices, Consumer<String> update) {
        int y = rowTop(row) + 12;
        int x = detailLeft + 7;
        int innerWidth = detailWidth - 14;
        for (int direction : new int[] {-1, 1}) {
            boolean previous = direction < 0;
            int next = Math.floorMod(choices.indexOf(current) + direction, choices.size());
            Component name = IndividualSheetScreen.trait(field, choices.get(next));
            var button = new AmeButton(previous ? x : x + innerWidth - 17, y, 17, 18,
                Component.literal(previous ? "<" : ">"), false, false, ignored -> {
                    update.accept(choices.get(next));
                    rebuildWidgets();
                });
            button.setTooltip(net.minecraft.client.gui.components.Tooltip.create(name));
            addRenderableWidget(button);
        }
    }

    private int rowTop(int row) {
        return top + 33 + row * ((panelHeight - 65) / 3);
    }

    private static Component label(CreationMode mode) {
        return Component.translatable("ame.mode." + mode.id());
    }

    private void submit() {
        waiting = true;
        rebuildWidgets();
        boolean custom = mode == CreationMode.CUSTOM;
        PacketDistributor.sendToServer(new CreationNetwork.Submit(mode.id(), custom ? race : "",
            custom ? constitution : "", custom ? talent : ""));
    }

    void resume(boolean invalid) {
        waiting = false;
        confirming = false;
        this.invalid = invalid;
        rebuildWidgets();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.blit(FRAME, left, top, panelWidth, panelHeight, 0F, 0F, 418, 235, 418, 235);
        int centerLeft = left + sidebarWidth + 4;
        int centerRight = detailLeft - 4;
        int panelBottom = footer - 4;
        panel(graphics, left + 5, top + 28, centerLeft - 4, panelBottom, 0xFF262321);
        panel(graphics, centerLeft, top + 28, centerRight, panelBottom, 0xFF23262B);
        panel(graphics, detailLeft, top + 28, left + panelWidth - 6, panelBottom, 0xFF2C2524);
        graphics.fill(left + panelWidth / 4, top + 7, left + panelWidth * 3 / 4, top + 25, 0xFF272327);
        graphics.drawCenteredString(font, title, left + panelWidth / 2, top + 11, TEXT);

        if (minecraft != null && minecraft.player != null && centerRight - centerLeft >= 26) {
            int resolution = Math.min((centerRight - centerLeft) / 2, (panelBottom - top - 52) * 2 / 5);
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, centerLeft + 2, top + 35,
                centerRight - 2, panelBottom - 8, resolution, 0.0625F, mouseX, mouseY, minecraft.player);
        }

        if (waiting) {
            details(graphics, Component.translatable("ame.creation.waiting"), top + 38);
        } else if (!confirming && mode == CreationMode.CUSTOM) {
            renderTrait(graphics, 0, "race", race);
            renderTrait(graphics, 1, "constitution", constitution);
            renderTrait(graphics, 2, "talent", talent);
        } else {
            graphics.drawString(font, label(mode), detailLeft + 7, top + 37, TEXT, false);
            if (mode == CreationMode.FREE || mode == CreationMode.CUSTOM) {
                boolean custom = mode == CreationMode.CUSTOM;
                summary(graphics, "race", custom ? race : "human", top + 54);
                summary(graphics, "lineage", "common", top + 69);
                summary(graphics, "constitution", custom ? constitution : "balanced", top + 84);
                summary(graphics, "talent", custom ? talent : "none", top + 99);
                summary(graphics, "conditions", "none", top + 114);
            } else details(graphics, Component.translatable("ame.creation." + mode.id()), top + 54);
        }
        graphics.fill(left + 5, footer - 2, left + panelWidth - 5, footer + 20, 0xFF282428);
        if (invalid) {
            graphics.drawCenteredString(font, Component.translatable("ame.creation.invalid"),
                left + panelWidth / 2, top + panelHeight - 9, 0xFFFF8888);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private static void panel(GuiGraphics graphics, int l, int t, int r, int b, int color) {
        graphics.fill(l, t, r, b, 0xFF91693F);
        graphics.fill(l + 1, t + 1, r - 1, b - 1, color);
    }

    private void renderTrait(GuiGraphics graphics, int row, String field, String value) {
        int y = rowTop(row);
        graphics.drawString(font, Component.translatable("ame.field." + field), detailLeft + 7, y, TEXT, false);
        graphics.enableScissor(detailLeft + 25, y + 12, detailLeft + detailWidth - 25, y + 30);
        graphics.drawCenteredString(font, IndividualSheetScreen.trait(field, value),
            detailLeft + detailWidth / 2, y + 17, TEXT);
        graphics.disableScissor();
        details(graphics, Component.translatable("ame.detail." + field + "." + value), y + 33);
    }

    private void summary(GuiGraphics graphics, String field, String value, int y) {
        details(graphics, IndividualSheetScreen.field(field, IndividualSheetScreen.trait(field, value)), y);
    }

    private void details(GuiGraphics graphics, Component message, int y) {
        graphics.drawWordWrap(font, message, detailLeft + 7, y, detailWidth - 14, TEXT);
    }

    @Override public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {}
    @Override public boolean isPauseScreen() { return false; }
    @Override public boolean shouldCloseOnEsc() { return !waiting; }
}
