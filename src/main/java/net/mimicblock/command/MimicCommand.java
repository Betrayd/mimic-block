package net.mimicblock.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.block.BlockState;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.server.command.CommandManager.RegistrationEnvironment;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public class MimicCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, RegistrationEnvironment environment){
        dispatcher.register(literal("getblockstate").requires(s -> s.hasPermissionLevel(2)).then(argument("location", BlockPosArgumentType.blockPos()).executes(MimicCommand::sendBlockState)));
    }

    private static int sendBlockState(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
        ServerWorld world = context.getSource().getWorld();
        if(world != null){
            BlockPos blockPos = BlockPosArgumentType.getBlockPos(context, "location");
            BlockState blockState = context.getSource().getWorld().getBlockState(blockPos);

            context.getSource().sendFeedback(() -> {
                String blockStateString = NbtHelper.fromBlockState(blockState).toString();
                return Text.literal("NBT BlockState of block at coordinates: ").formatted(Formatting.WHITE).append(Text.literal(blockStateString)
                        .setStyle(Style.EMPTY.withClickEvent(
                                new ClickEvent(
                                        ClickEvent.Action.COPY_TO_CLIPBOARD,
                                        blockStateString))
                                .withHoverEvent(new HoverEvent(
                                        HoverEvent.Action.SHOW_TEXT,
                                        Text.literal("Click to copy.")
                                .formatted(Formatting.WHITE))))
                        .formatted(Formatting.AQUA, Formatting.UNDERLINE));
                }, false);
            return 1;
        }
        return 0;
    }
}