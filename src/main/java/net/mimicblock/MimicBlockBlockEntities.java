package net.mimicblock;

import eu.pb4.polymer.core.api.block.PolymerBlockUtils;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mimicblock.block.MimicBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MimicBlockBlockEntities {
    public static BlockEntityType<MimicBlockEntity> MIMIC = Registry.register(
            Registries.BLOCK_ENTITY_TYPE, Identifier.of(EntrypointMimicBlock.MOD_ID, "block"),
            FabricBlockEntityTypeBuilder.create(
                    MimicBlockEntity::new,
                    MimicBlockBlocks.MIMIC
            ).build()
    );

    public static void register() {
        PolymerBlockUtils.registerBlockEntity(MIMIC);
    }
}
