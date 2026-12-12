package com.hitboxplus;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Menú inicial. Los controles ya modifican y guardan la configuración. */
public final class HitboxPlusScreen extends Screen {
    private final Screen parent;
    private int left;
    private int top;

    public HitboxPlusScreen(Screen parent) {
        super(Text.literal("HitboxPlus"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        left = width / 2 - 115;
        top = height / 2 - 105;
        HitboxPlusConfig c = HitboxPlusConfig.get();
        clearChildren();

        addDrawableChild(ButtonWidget.builder(toggleText(), b -> {
            c.hitboxesEnabled = !c.hitboxesEnabled; HitboxPlusConfig.save(); rebuild();
        }).dimensions(left, top, 230, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Centro: blanco fijo"), b -> {})
                .dimensions(left, top + 27, 230, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Color puntas: " + hex(c.tipColor)), b -> {
            c.tipColor = nextColor(c.tipColor); HitboxPlusConfig.save(); rebuild();
        }).dimensions(left, top + 54, 230, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Grosor: " + String.format("%.1f", c.lineThickness) + "  [-]"), b -> {
            c.lineThickness = c.lineThickness <= 1.0f ? 10.0f : c.lineThickness - 0.5f;
            HitboxPlusConfig.save(); rebuild();
        }).dimensions(left, top + 81, 112, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Grosor +"), b -> {
            c.lineThickness = c.lineThickness >= 10.0f ? 1.0f : c.lineThickness + 0.5f;
            HitboxPlusConfig.save(); rebuild();
        }).dimensions(left + 118, top + 81, 112, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Cuadradito: " + Math.round(c.squareSize * 100) + "%  [-]"), b -> {
            c.squareSize = c.squareSize <= 0.10f ? 1.0f : c.squareSize - 0.05f;
            HitboxPlusConfig.save(); rebuild();
        }).dimensions(left, top + 108, 112, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Cuadradito +"), b -> {
            c.squareSize = c.squareSize >= 1.0f ? 0.10f : c.squareSize + 0.05f;
            HitboxPlusConfig.save(); rebuild();
        }).dimensions(left + 118, top + 108, 112, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Volver"), b -> close())
                .dimensions(left, top + 135, 230, 20).build());
    }

    private Text toggleText() {
        return Text.literal("Hitboxes: " + (HitboxPlusConfig.get().hitboxesEnabled ? "Activadas" : "Desactivadas"));
    }

    private static int nextColor(int color) {
        int[] colors = {0xFFFFFFFF, 0xFF55AAFF, 0xFF55FF55, 0xFFFFAA00, 0xFFFF55FF, 0xFFFF5555};
        for (int i = 0; i < colors.length; i++) if (colors[i] == color) return colors[(i + 1) % colors.length];
        return colors[0];
    }

    private static String hex(int color) { return String.format("#%06X", color & 0xFFFFFF); }

    private void rebuild() { clearAndInit(); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, top - 22, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() { client.setScreen(parent); }
}
