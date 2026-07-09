package net.mimicblock.block;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.mimicblock.MimicBlockBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class MimicBlockEntity extends BlockEntity {
    private BlockState mimicState = Blocks.AIR.getDefaultState();

    public MimicBlockEntity(BlockPos pos, BlockState state) {
        super(MimicBlockBlockEntities.MIMIC, pos, state);
    }

    public BlockState getMimicState() {
        return mimicState;
    }

    public void setMimicState(BlockState state) {
        this.mimicState = state;
        markDirty();

        if (!world.isClient) {
            sendFakeBlock();
        }
    }

    private void sendFakeBlock() {
        for (ServerPlayerEntity player : PlayerLookup.tracking(
                (ServerWorld) world, pos
        )) {
            player.networkHandler.sendPacket(
                    new BlockUpdateS2CPacket(pos, mimicState)
            );
        }
    }

    @Override
    public void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);

        nbt.put("MimicState", NbtHelper.fromBlockState(mimicState));
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);

        if (nbt.contains("MimicState")) {
            RegistryEntryLookup<Block> registryEntryLookup = this.world != null
                    ? this.world.createCommandRegistryWrapper(RegistryKeys.BLOCK)
                    : Registries.BLOCK.getReadOnlyWrapper();
            mimicState = NbtHelper.toBlockState(registryEntryLookup, nbt.getCompound("MimicState"));
        }
    }
}
