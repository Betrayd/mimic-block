package net.mimicblock.block;

import com.mojang.serialization.MapCodec;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;

public class MimicBlock extends BlockWithEntity implements PolymerBlock {
    public static final EnumProperty<SOLID_STATE> SOLID = EnumProperty.of("mode", SOLID_STATE.class);

    public MimicBlock(Settings settings) {
        super(settings);

        this.setDefaultState(
            this.getDefaultState()
                .with(SOLID, SOLID_STATE.SOLID)
        );
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return createCodec(MimicBlock::new);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(SOLID);
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new MimicBlockEntity(pos, state);
    }

    @Override
    public Block getPolymerBlock(BlockState state) {
        if(state.get(SOLID) == SOLID_STATE.SOLID){
            return Blocks.BARRIER;
        }
        return Blocks.AIR;
    }

    @Override
    public void onPolymerBlockSend(BlockState state, BlockPos.Mutable pos, ServerPlayerEntity player) {
        BlockEntity be = player.getWorld().getBlockEntity(pos);

        if (be instanceof MimicBlockEntity mimic) {
            player.networkHandler.sendPacket(new BlockUpdateS2CPacket(pos, mimic.getMimicState()));
        }
    }

    public static enum SOLID_STATE implements StringIdentifiable {
        EMPTY,
        SOLID;

        @Override
        public String asString() {
            return name().toLowerCase();
        }
    }
}
