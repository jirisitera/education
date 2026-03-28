package com.japicraft.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import org.bukkit.entity.Player;

public class ApexCommand {
    public static LiteralCommandNode<CommandSourceStack> getCommand() {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("edu")
                .then(Commands.literal("freeze")
                        .then(Commands.argument("player", ArgumentTypes.player())
                                .executes(ApexCommand::freeze)
                        )
                )
                .then(Commands.literal("unfreeze")
                        .then(Commands.argument("player", ArgumentTypes.player())
                                .executes(ApexCommand::unfreeze)
                        )
                );
        return command.build();
    }
    private static int freeze(CommandContext<CommandSourceStack> ctx) {
        Player player = (Player) ctx.getSource().getExecutor();
        if (player == null) {
            return 0;
        }
        return 1;
    }
    private static int unfreeze(CommandContext<CommandSourceStack> ctx) {
        Player player = (Player) ctx.getSource().getExecutor();
        if (player == null) {
            return 0;
        }
        return 1;
    }
}
