package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.common.BonusChecker;
import com.mapter.opacbonusclaims.common.BonusClaimsAdder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ItemUseClaim {

    public static TypedActionResult<ItemStack> onUseItem(PlayerEntity player, World world, Hand hand) {
        if (world.isClient()) return TypedActionResult.pass(player.getStackInHand(hand));

        ItemStack item = player.getStackInHand(hand);

        if (!(player instanceof ServerPlayerEntity serverPlayer)) return TypedActionResult.pass(item);

        int amount = getClaimAmount(item);
        if (amount <= 0) return TypedActionResult.pass(item);

        BonusClaimsAdder.addBonusClaims(serverPlayer, amount);
        int bonusUpdated = BonusChecker.getBonusClaims(serverPlayer);

        serverPlayer.sendMessage(
                Text.translatable("message.opacbonusclaims.claims.added",
                        serverPlayer.getName(), amount, bonusUpdated).formatted(Formatting.GREEN)
        );

        item.decrement(1);
        return TypedActionResult.success(item);
    }

    private static int getClaimAmount(ItemStack item) {
        if (item.isOf(ModItems.COMMON_CLAIM)) return 1;
        if (item.isOf(ModItems.UNCOMMON_CLAIM)) return 3;
        if (item.isOf(ModItems.RARE_CLAIM)) return 5;
        if (item.isOf(ModItems.EPIC_CLAIM)) return 10;
        return 0;
    }
}
