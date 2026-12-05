package esperanza.ame.client;

import esperanza.ame.individual.IndividualSheet;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class IndividualSheetScreen extends Screen {
    private final IndividualSheet sheet;

    IndividualSheetScreen(IndividualSheet sheet) {
        super(Component.translatable("ame.sheet.title"));
        this.sheet = sheet;
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
            .bounds(width / 2 - 75, height / 2 + 68, 150, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int top = height / 2 - 74;
        graphics.drawCenteredString(font, title, width / 2, top - 14, 0xFFFFFF);
        var conditions = Component.empty();
        for (String condition : sheet.conditions()) {
            if (!conditions.getSiblings().isEmpty()) conditions.append(", ");
            conditions.append(trait("conditions", condition));
        }
        Component[] rows = {
            field("name", Component.literal(sheet.name())),
            field("mode", Component.translatable("ame.mode." + sheet.mode())),
            field("race", trait("race", sheet.race())),
            field("lineage", trait("lineage", sheet.lineage())),
            field("constitution", trait("constitution", sheet.constitution())),
            field("talent", trait("talent", sheet.talent())),
            field("conditions", sheet.conditions().isEmpty() ? trait("conditions", "none") : conditions),
            field("mana", Component.literal(sheet.mana() + " / " + sheet.manaCapacity())),
            field("aura", Component.literal(sheet.aura() + " / " + sheet.auraCapacity()))
        };
        for (int i = 0; i < rows.length; i++) {
            graphics.drawString(font, rows[i], width / 2 - 106, top + i * 15, 0xFFFFFF);
        }
    }

    static Component field(String field, Component value) {
        return Component.translatable("ame.sheet.field", Component.translatable("ame.field." + field), value);
    }

    static Component trait(String field, String value) {
        return Component.translatable(value.isEmpty() ? "ame.sheet.unknown" : "ame.trait." + field + "." + value);
    }

    @Override public boolean isPauseScreen() { return false; }
}
