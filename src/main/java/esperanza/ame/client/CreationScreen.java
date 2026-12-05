package esperanza.ame.client;

import esperanza.ame.individual.CreationCatalog;
import esperanza.ame.individual.CreationMode;
import esperanza.ame.individual.CreationNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

final class CreationScreen extends Screen {
    private CreationMode mode = CreationMode.FREE;
    private String race = "human";
    private String constitution = "balanced";
    private String talent = "none";
    private boolean confirming;
    private boolean waiting;
    private boolean invalid;

    CreationScreen() {
        super(Component.translatable("ame.creation.title"));
    }

    @Override
    protected void init() {
        int left = width / 2 - 105;
        int top = height / 2 - 68;
        if (waiting) return;
        if (confirming) {
            addRenderableWidget(Button.builder(Component.translatable("gui.back"), button -> {
                confirming = false;
                rebuildWidgets();
            }).bounds(left, top + 124, 100, 20).build());
            addRenderableWidget(Button.builder(Component.translatable("ame.creation.confirm"), button -> submit())
                .bounds(left + 110, top + 124, 100, 20).build());
            return;
        }
        addRenderableWidget(CycleButton.<CreationMode>builder(value -> Component.translatable("ame.mode." + value.id()))
            .withValues(CreationMode.values()).withInitialValue(mode)
            .create(left, top, 210, 20, Component.translatable("ame.field.mode"), (button, value) -> {
                mode = value;
                setTraitWidgetsActive();
            }));
        addTrait(left, top + 24, "race", CreationCatalog.RACES, race, value -> race = value);
        addTrait(left, top + 48, "constitution", CreationCatalog.CONSTITUTIONS, constitution, value -> constitution = value);
        addTrait(left, top + 72, "talent", CreationCatalog.TALENTS, talent, value -> talent = value);
        setTraitWidgetsActive();
        addRenderableWidget(Button.builder(Component.translatable("ame.creation.review"), button -> {
            confirming = true;
            invalid = false;
            rebuildWidgets();
        }).bounds(left, top + 124, 210, 20).build());
    }

    private void addTrait(int x, int y, String field, List<String> choices, String selected,
                          java.util.function.Consumer<String> update) {
        addRenderableWidget(CycleButton.<String>builder(value -> IndividualSheetScreen.trait(field, value))
            .withValues(choices).withInitialValue(selected)
            .create(x, y, 210, 20, Component.translatable("ame.field." + field),
                (button, value) -> update.accept(value)));
    }

    private void setTraitWidgetsActive() {
        for (int i = 1; i <= 3; i++) {
            if (children().get(i) instanceof CycleButton<?> button) {
                button.visible = mode == CreationMode.CUSTOM;
                button.active = button.visible;
            }
        }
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
        super.render(graphics, mouseX, mouseY, partialTick);
        int top = height / 2 - 68;
        line(graphics, title, top - 20, 0xFFFFFF);
        if (waiting) {
            line(graphics, Component.translatable("ame.creation.waiting"), top + 36, 0xFFFFFF);
        } else if (confirming) {
            line(graphics, Component.translatable("ame.mode." + mode.id()), top, 0xFFFFFF);
            if (mode == CreationMode.FREE || mode == CreationMode.CUSTOM) {
                boolean custom = mode == CreationMode.CUSTOM;
                preview(graphics, "race", custom ? race : "human", top + 17);
                preview(graphics, "lineage", "common", top + 32);
                preview(graphics, "constitution", custom ? constitution : "balanced", top + 47);
                preview(graphics, "talent", custom ? talent : "none", top + 62);
                preview(graphics, "conditions", "none", top + 77);
            } else {
                line(graphics, Component.translatable("ame.creation." + mode.id()), top + 32, 0xFFFFFF);
            }
        } else {
            line(graphics, Component.translatable(invalid ? "ame.creation.invalid" : "ame.creation.predisposition"),
                top + 103, invalid ? 0xFF7777 : 0xFFFFFF);
        }
    }

    private void preview(GuiGraphics graphics, String field, String value, int y) {
        line(graphics, IndividualSheetScreen.field(field, IndividualSheetScreen.trait(field, value)), y, 0xFFFFFF);
    }

    private void line(GuiGraphics graphics, Component text, int y, int color) {
        graphics.drawCenteredString(font, text, width / 2, y, color);
    }

    @Override public boolean isPauseScreen() { return false; }
    @Override public boolean shouldCloseOnEsc() { return !waiting; }
}
