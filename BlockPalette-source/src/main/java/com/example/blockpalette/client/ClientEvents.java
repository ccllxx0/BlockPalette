package com.example.blockpalette.client;

import com.example.blockpalette.BlockPaletteMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BlockPaletteMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ClientEvents {
    private static boolean pinned = false;
    private static int selected = 0;

    private ClientEvents() {}

    public static PaletteData.Palette current() {
        return PaletteData.ALL.get(Math.floorMod(selected, PaletteData.ALL.size()));
    }

    public static void setPinned(boolean value) {
        pinned = value;
    }

    public static void movePalette(int direction) {
        selected = Math.floorMod(selected + direction, PaletteData.ALL.size());
    }

    public static boolean isPinned() {
        return pinned;
    }

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen screen)) return;

        int left = (screen.width - 176) / 2;
        int top = (screen.height - 166) / 2;

        event.addListener(Button.builder(Component.literal("🎨"), button ->
                Minecraft.getInstance().setScreen(new PaletteScreen()))
            .bounds(left + 180, top + 5, 24, 20)
            .tooltip(net.minecraft.client.gui.components.Tooltip.create(Component.literal("Открыть палитры блоков")))
            .build());
    }

    @SubscribeEvent
    public static void onGuiRender(RenderGuiEvent.Post event) {
        if (!pinned || Minecraft.getInstance().player == null) return;

        var gui = event.getGuiGraphics();
        var palette = current();
        int slot = 22;
        int gap = 3;
        int total = 5 * slot + 4 * gap;
        int x = gui.guiWidth() - total - 8;
        int y = 8;

        gui.fill(x - 4, y - 4, x + total + 4, y + 39, 0xB8202020);
        for (int i = 0; i < 5; i++) {
            ItemStack stack = new ItemStack(palette.blocks().get(i).asItem());
            int sx = x + i * (slot + gap);
            gui.fill(sx, y, sx + slot, y + slot, 0xFF555555);
            gui.renderItem(stack, sx + 3, y + 3);
            gui.renderItemDecorations(Minecraft.getInstance().font, stack, sx + 3, y + 3);
            String name = stack.getHoverName().getString();
            gui.drawString(Minecraft.getInstance().font, name, sx + slot / 2 - Minecraft.getInstance().font.width(name) / 2,
                y + 25, 0xFFFFFFFF, true);
        }
    }
}
