package com.mapter.opacbonusclaims.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.player.config.api.IPlayerConfigAPI;
import xaero.pac.common.server.player.config.api.PlayerConfigOptions;

public class BonusForceloadsCommand {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("opacbonusclaims")
            .requires(source -> source.hasPermissionLevel(2))
            .then(CommandManager.literal("forceloads")
                .then(CommandManager.argument("target", EntityArgumentType.player())
                    .then(CommandManager.literal("plus")
                        .then(CommandManager.argument("amount", IntegerArgumentType.integer(1))
                            .executes(ctx -> modifyForceloads(ctx, IntegerArgumentType.getInteger(ctx, "amount"))))
                    )
                    .then(CommandManager.literal("minus")
                        .then(CommandManager.argument("amount", IntegerArgumentType.integer(1))
                            .executes(ctx -> modifyForceloads(ctx, -IntegerArgumentType.getInteger(ctx, "amount"))))
                    )
                )
            )
        );
    }

    private static int modifyForceloads(CommandContext<ServerCommandSource> context, int amount) throws CommandSyntaxException {
        ServerPlayerEntity target = EntityArgumentType.getPlayer(context, "target");
        IPlayerConfigAPI playerConfigAPI = OpenPACServerAPI.get(context.getSource().getServer())
            .getPlayerConfigs().getLoadedConfig(target.getUuid());

        int current = playerConfigAPI.getEffective(PlayerConfigOptions.BONUS_CHUNK_FORCELOADS);
        int newAmount = Math.max(0, current + amount);
        playerConfigAPI.tryToSet(PlayerConfigOptions.BONUS_CHUNK_FORCELOADS, newAmount);

        String key = amount > 0 ? "message.opacbonusclaims.forceloads.added" : "message.opacbonusclaims.forceloads.removed";
        Formatting color = amount > 0 ? Formatting.GREEN : Formatting.GOLD;
        Text message = Text.translatable(key, target.getName(), Math.abs(amount), newAmount).formatted(color);

        boolean samePlayer = context.getSource().getEntity() instanceof ServerPlayerEntity sp
            && sp.getUuid().equals(target.getUuid());

        context.getSource().sendFeedback(() -> message, false);
        if (!samePlayer) {
            target.sendMessage(message);
        }
        return 1;
    }
}
