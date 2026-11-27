package com.orbitalcannon;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class OrbitalCannonConfigScreen extends Screen {
    private final Screen parent;

    public OrbitalCannonConfigScreen(Screen parent) {
        super(Text.literal("Orbital Cannon Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = this.height / 4;

        addDrawableChild(ButtonWidget.builder(modeText(), button -> {
            OrbitalCannonClient.setVisualMode(!OrbitalCannonClient.isVisualMode());
            button.setMessage(modeText());
        }).dimensions(center - 105, y, 210, 20).build());

        addDrawableChild(ButtonWidget.builder(sizeText(), button -> {
            int next = OrbitalCannonClient.getVisualSize() + 10;
            if (next > 100) next = 10;
            OrbitalCannonClient.setVisualSize(next);
            button.setMessage(sizeText());
        }).dimensions(center - 105, y + 28, 210, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(center - 105, y + 64, 210, 20).build());
    }

    private static Text modeText() {
        return Text.literal("Effect mode: " + (OrbitalCannonClient.isVisualMode() ? "Visual only" : "Visual only"));
    }

    private static Text sizeText() {
        return Text.literal("Visual size: " + OrbitalCannonClient.getVisualSize());
    }

    @Override
    public void close() {
        if (this.client != null) this.client.setScreen(parent);
    }

    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 24, 0xFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Hold a fishing rod and press G to trigger the sky effect."),
                this.width / 2, this.height / 4 + 104, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }
}
