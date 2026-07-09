package net.mimicblock;

import net.mimicblock.block.MimicBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MimicBlockBlocks {
    public static Block MIMIC;

    public static void register() {
        MIMIC = Registry.register(
                Registries.BLOCK,
                Identifier.of(EntrypointMimicBlock.MOD_ID, "mimic"),
                new MimicBlock(
                        MimicBlock.Settings.create()
                        .strength(-1.0F, 3600000.0F)
                        .dropsNothing()
                        .allowsSpawning(Blocks::never)
                )
        );
    }
}
