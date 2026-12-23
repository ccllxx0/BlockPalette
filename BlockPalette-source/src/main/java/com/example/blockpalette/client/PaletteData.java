package com.example.blockpalette.client;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public final class PaletteData {
    private PaletteData() {}

    public record Palette(String style, List<Block> blocks) {}

    // Только ванильные блоки. В каждой подборке ровно пять блоков.
    public static final List<Palette> ALL = List.of(
        p("Средневековая крепость", Blocks.STONE_BRICKS, Blocks.CRACKED_STONE_BRICKS, Blocks.MOSSY_STONE_BRICKS, Blocks.DEEPSLATE_TILES, Blocks.SPRUCE_PLANKS),
        p("Средневековый город", Blocks.COBBLESTONE, Blocks.MOSSY_COBBLESTONE, Blocks.OAK_PLANKS, Blocks.STONE_BRICKS, Blocks.DARK_OAK_LOG),
        p("Тёплый коттедж", Blocks.OAK_PLANKS, Blocks.STRIPPED_OAK_LOG, Blocks.BRICKS, Blocks.MUD_BRICKS, Blocks.MOSS_BLOCK),
        p("Лесной дом", Blocks.SPRUCE_PLANKS, Blocks.SPRUCE_LOG, Blocks.MOSS_BLOCK, Blocks.MOSSY_COBBLESTONE, Blocks.MANGROVE_ROOTS),
        p("Тёмный лес", Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_LOG, Blocks.DEEPSLATE_BRICKS, Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS),
        p("Современный белый", Blocks.QUARTZ_BLOCK, Blocks.QUARTZ_PILLAR, Blocks.WHITE_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE, Blocks.GLASS),
        p("Современный серый", Blocks.SMOOTH_STONE, Blocks.POLISHED_ANDESITE, Blocks.GRAY_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE, Blocks.TINTED_GLASS),
        p("Современный контраст", Blocks.WHITE_CONCRETE, Blocks.BLACK_CONCRETE, Blocks.GRAY_CONCRETE, Blocks.QUARTZ_BLOCK, Blocks.BLACKSTONE),
        p("Песчаная вилла", Blocks.SANDSTONE, Blocks.CUT_SANDSTONE, Blocks.SMOOTH_SANDSTONE, Blocks.TERRACOTTA, Blocks.OAK_PLANKS),
        p("Пустынный храм", Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE, Blocks.RED_SANDSTONE, Blocks.SMOOTH_RED_SANDSTONE, Blocks.ORANGE_TERRACOTTA),
        p("Горная хижина", Blocks.SPRUCE_LOG, Blocks.COBBLED_DEEPSLATE, Blocks.STONE, Blocks.COBBLESTONE, Blocks.SPRUCE_PLANKS),
        p("Снежная база", Blocks.SNOW_BLOCK, Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.SPRUCE_PLANKS, Blocks.QUARTZ_BLOCK),
        p("Ледяной дворец", Blocks.PACKED_ICE, Blocks.BLUE_ICE, Blocks.CYAN_STAINED_GLASS, Blocks.QUARTZ_BLOCK, Blocks.SNOW_BLOCK),
        p("Океанский дом", Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE, Blocks.CYAN_CONCRETE, Blocks.SEA_LANTERN),
        p("Бирюзовый стиль", Blocks.WARPED_PLANKS, Blocks.WARPED_STEM, Blocks.CYAN_TERRACOTTA, Blocks.PRISMARINE, Blocks.DARK_PRISMARINE),
        p("Нижний мир", Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE, Blocks.CRIMSON_PLANKS, Blocks.NETHER_BRICKS, Blocks.MAGMA_BLOCK),
        p("Багровый", Blocks.CRIMSON_PLANKS, Blocks.CRIMSON_STEM, Blocks.NETHER_BRICKS, Blocks.RED_NETHER_BRICKS, Blocks.BLACKSTONE),
        p("Эндер", Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR, Blocks.OBSIDIAN, Blocks.END_STONE_BRICKS, Blocks.MAGENTA_STAINED_GLASS),
        p("Японский сад", Blocks.CHERRY_PLANKS, Blocks.CHERRY_LOG, Blocks.MOSS_BLOCK, Blocks.PINK_TERRACOTTA, Blocks.BAMBOO_PLANKS),
        p("Сакура", Blocks.CHERRY_PLANKS, Blocks.PINK_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.PINK_TERRACOTTA, Blocks.STRIPPED_CHERRY_LOG),
        p("Пастель", Blocks.PINK_CONCRETE, Blocks.LIME_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.PEARLESCENT_FROGLIGHT),
        p("Розово-белый", Blocks.PINK_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.QUARTZ_BLOCK, Blocks.PINK_TERRACOTTA, Blocks.CHERRY_PLANKS),
        p("Медный индустриальный", Blocks.COPPER_BLOCK, Blocks.EXPOSED_COPPER, Blocks.CUT_COPPER, Blocks.ANDESITE, Blocks.TUFF_BRICKS),
        p("Старинная фабрика", Blocks.BRICKS, Blocks.ANDESITE, Blocks.COPPER_BLOCK, Blocks.DARK_OAK_PLANKS, Blocks.CHAIN),
        p("Каменный минимализм", Blocks.STONE, Blocks.SMOOTH_STONE, Blocks.ANDESITE, Blocks.POLISHED_ANDESITE, Blocks.STONE_BRICKS),
        p("Глубинный сланец", Blocks.DEEPSLATE, Blocks.COBBLED_DEEPSLATE, Blocks.POLISHED_DEEPSLATE, Blocks.DEEPSLATE_BRICKS, Blocks.TUFF),
        p("Зелёный оазис", Blocks.MOSS_BLOCK, Blocks.MOSSY_STONE_BRICKS, Blocks.MANGROVE_PLANKS, Blocks.MUD_BRICKS, Blocks.BAMBOO_PLANKS),
        p("Фермерский дом", Blocks.OAK_PLANKS, Blocks.HAY_BLOCK, Blocks.MUD_BRICKS, Blocks.OAK_LOG, Blocks.COMPOSTER),
        p("Рыбацкая деревня", Blocks.SPRUCE_PLANKS, Blocks.BARREL, Blocks.COBBLESTONE, Blocks.MOSSY_COBBLESTONE, Blocks.STRIPPED_SPRUCE_LOG),
        p("Золотой дворец", Blocks.GOLD_BLOCK, Blocks.YELLOW_TERRACOTTA, Blocks.SMOOTH_SANDSTONE, Blocks.QUARTZ_BLOCK, Blocks.GLOWSTONE)
    );

    private static Palette p(String name, Block a, Block b, Block c, Block d, Block e) {
        return new Palette(name, List.of(a, b, c, d, e));
    }
}
