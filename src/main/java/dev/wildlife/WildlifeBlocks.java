package dev.wildlife;

import dev.wildlife.block.SlimeMoldBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class WildlifeBlocks {
    public static final Block SLIME_MOLD = register(
            "slime_mold",
            new SlimeMoldBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.15F)
                    .noCollision()
                    .randomTicks())
    );

    public static final Block ANT_HILL = register(
            "ant_hill",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .strength(0.8F))
    );

    public static final Block TERMITE_MOUND = register(
            "termite_mound",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(1.0F))
    );

    private WildlifeBlocks() {
    }

    private static Block register(String name, Block block) {
        var id = WildlifeMod.id(name);
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        var itemKey = ResourceKey.create(Registries.ITEM, id);
        Registry.register(
                BuiltInRegistries.ITEM,
                id,
                new BlockItem(block, new Item.Properties().setId(itemKey))
        );
        return block;
    }

    public static void register() {
        // Loading this class registers the blocks and their inventory items.
    }
}
