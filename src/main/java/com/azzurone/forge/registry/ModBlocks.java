package com.azzurone.forge.registry;

import com.azzurone.forge.AzzuronesForge;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.Registry;

public final class ModBlocks {
    public static final Block WEAPON_FORGE = register(
            "weapon_forge",
            new Block(BlockBehaviour.Properties.of()
                    .strength(3.5F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL))
    );

    private static Block register(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(AzzuronesForge.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        block = new Block(BlockBehaviour.Properties.ofFullCopy(block));
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        Registry.register(BuiltInRegistries.ITEM, id,
                new BlockItem(block, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
        return block;
    }

    public static void initialize() {
        // Loads the registered block fields.
    }

    private ModBlocks() {}
}
