package com.example.blockpalette.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class PaletteScreen extends Screen {
    public PaletteScreen() {
        super(Component.literal("BlockPalette"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        addRenderableWidget(Button.builder(Component.literal("←"), b -> change(-1))
            .bounds(cx - 118, cy + 43, 30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("→"), b -> change(1))
            .bounds(cx + 88, cy + 43, 30, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal(ClientEvents.isPinned() ? "Открепить 📌" : "Закрепить 📌"),
                b -> {
                    ClientEvents.setPinned(!ClientEvents.isPinned());
                    this.clearWidgets();
                    this.init();
                })
            .bounds(cx - 65, cy + 43, 130, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Закрыть"),
                b -> this.minecraft.setScreen(null))
            .bounds(cx - 40, cy + 70, 80, 20).build());
    }

    private void change(int direction) {
        ClientEvents.movePalette(direction);
        this.clearWidgets();
        this.init();
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(gui, mouseX, mouseY, partialTick);
        int cx = this.width / 2;
        int cy = this.height / 2;
        var palette = ClientEvents.current();

        gui.fill(cx - 132, cy - 72, cx + 132, cy + 99, 0xE0202020);
        gui.drawCenteredString(this.font, "BlockPalette", cx, cy - 62, 0xFFFFFF);
        gui.drawCenteredString(this.font, palette.style(), cx, cy - 43, 0xFFFFD080);

        for (int i = 0; i < 5; i++) {
            ItemStack stack = new ItemStack(palette.blocks().get(i).asItem());
            int x = cx - 112 + i * 46;
            int y = cy - 12;
            gui.fill(x, y, x + 36, y + 36, 0xFF555555);
            gui.renderItem(stack, x + 10, y + 9);
            String name = stack.getHoverName().getString();
            gui.drawCenteredString(this.font, name, x + 18, y + 39, 0xFFFFFF);
        }

        gui.drawCenteredString(this.font,
            (PaletteData.ALL.indexOf(palette) + 1) + " / " + PaletteData.ALL.size(),
            cx, cy + 30, 0xAAAAAA);

        super.render(gui, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
