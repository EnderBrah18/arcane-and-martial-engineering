package esperanza.ame.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

final class AmeButton extends Button {
    private final boolean parchment;
    private final boolean selected;

    AmeButton(int x, int y, int width, int height, Component label, boolean parchment, boolean selected, OnPress press) {
        super(x, y, width, height, label, press, DEFAULT_NARRATION);
        this.parchment = parchment;
        this.selected = selected;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int left = getX();
        int top = getY();
        boolean emphasized = isHoveredOrFocused() || selected;
        int edge = parchment ? (emphasized ? 0xFF804717 : 0xFFB68952) : 0xFFAB8150;
        int fill = parchment ? (emphasized ? 0xFFFFD797 : 0xFFF6E0B3)
            : (emphasized ? 0xFF6C451D : 0xFF252427);
        graphics.fill(left + 1, top, left + width - 1, top + height, edge);
        graphics.fill(left, top + 1, left + width, top + height - 1, edge);
        graphics.fill(left + 1, top + 1, left + width - 1, top + height - 1, fill);
        var font = Minecraft.getInstance().font;
        if (parchment) {
            graphics.drawString(font, getMessage(), left + (width - font.width(getMessage())) / 2,
                top + (height - font.lineHeight) / 2, 0xFF37200F, false);
        } else renderString(graphics, font, 0xFFF8E5C1);
    }
}
