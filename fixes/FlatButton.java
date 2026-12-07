package com.atsm.screen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;

public class FlatButton extends ButtonWidget {
    private final boolean accent;

    public FlatButton(int x, int y, int w, int h, net.minecraft.text.Text text, boolean accent, PressAction action) {
        super(x, y, w, h, text, action, DEFAULT_NARRATION_SUPPLIER);
        this.accent = accent;
    }

    @Override
    public void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int x = getX(), y = getY(), w = getWidth(), h = getHeight();
        int fill;
        if (accent) fill = isHovered() ? 0xFF6CC6FF : 0xFF3A9BDC;
        else fill = isHovered() ? 0xDD1F4560 : 0xCC0E1620;
        ctx.fill(x, y, x + w, y + h, fill);
        if (isHovered() && !accent) ctx.fill(x, y, x + 2, y + h, 0xFF4DB6F5);
        MinecraftClient mc = MinecraftClient.getInstance();
        ctx.drawCenteredTextWithShadow(mc.textRenderer, getMessage(), x + w / 2, y + (h - 8) / 2, 0xFFFFFFFF);
    }
    }
