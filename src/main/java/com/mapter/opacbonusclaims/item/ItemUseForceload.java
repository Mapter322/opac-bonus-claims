package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.common.BonusChecker;
import com.mapter.opacbonusclaims.common.BonusForceloadsAdder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ItemUseForceload {

    public static TypedActionResult<ItemStack> onUseItem(PlayerEntity player, World world, Hand hand) {
        if (world.isClient()) return TypedActionResult.pass(player.getStackInHand(hand));

        ItemStack item = player.getStackInHand(hand);

        if (!(player instanceof ServerPlayerEntity serverPlayer)) return TypedActionResult.pass(item);

        int amount = getForceloadAmount(item);
        if (amount <= 0) return TypedActionResult.pass(item);

        BonusForceloadsAdder.addBonusForceloads(serverPlayer, amount);
        int bonusUpdated = BonusChecker.getBonusForceloads(serverPlayer);

        serverPlayer.sendMessage(
                Text.translatable("message.opacbonusclaims.forceloads.added",
                        serverPlayer.getName(), amount, bonusUpdated).formatted(Formatting.GREEN)
        );

        item.decrement(1);
        return TypedActionResult.success(item);
    }

    private static int getForceloadAmount(ItemStack item) {
        if (item.isOf(ModItems.COMMON_FORCELOAD)) return 1;
        if (item.isOf(ModItems.UNCOMMON_FORCELOAD)) return 3;
        if (item.isOf(ModItems.RARE_FORCELOAD)) return 5;
        if (item.isOf(ModItems.EPIC_FORCELOAD)) return 10;
        return 0;
    }
}
