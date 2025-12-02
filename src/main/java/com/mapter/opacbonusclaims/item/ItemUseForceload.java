package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.common.BonusChecker;
import com.mapter.opacbonusclaims.common.BonusForceloadsAdder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = "opacbonusclaims", bus = EventBusSubscriber.Bus.GAME)
public class ItemUseForceload {

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {

        if (event.getLevel().isClientSide()) return;

        var player = event.getEntity();
        ItemStack item = event.getItemStack();


        if (item.getItem() == ModItems.COMMON_FORCELOAD.get()) {
            if (player instanceof ServerPlayer serverPlayer) {

                BonusForceloadsAdder.addBonusForceloads(serverPlayer, 1);

                int bonusUpdated = BonusChecker.getBonusForceloads(serverPlayer);


                serverPlayer.sendSystemMessage(
                        Component.translatable("message.opacbonusclaims.forceloads.added",
                                serverPlayer.getName(), 1, bonusUpdated).withStyle(ChatFormatting.GREEN)
                );


                item.shrink(1);
            }
        }


        else if (item.getItem() == ModItems.UNCOMMON_FORCELOAD.get()) {
            if (player instanceof ServerPlayer serverPlayer) {

                BonusForceloadsAdder.addBonusForceloads(serverPlayer, 3);


                int bonusUpdated = BonusChecker.getBonusForceloads(serverPlayer);


                serverPlayer.sendSystemMessage(
                        Component.translatable("message.opacbonusclaims.forceloads.added",
                                serverPlayer.getName(), 3, bonusUpdated).withStyle(ChatFormatting.GREEN)
                );


                item.shrink(1);
            }
        }


        else if (item.getItem() == ModItems.RARE_FORCELOAD.get()) {
            if (player instanceof ServerPlayer serverPlayer) {

                BonusForceloadsAdder.addBonusForceloads(serverPlayer, 5);


                int bonusUpdated = BonusChecker.getBonusForceloads(serverPlayer);


                serverPlayer.sendSystemMessage(
                        Component.translatable("message.opacbonusclaims.forceloads.added",
                                serverPlayer.getName(), 5, bonusUpdated).withStyle(ChatFormatting.GREEN)
                );


                item.shrink(1);
            }
        }

        else if (item.getItem() == ModItems.EPIC_FORCELOAD.get()) {
            if (player instanceof ServerPlayer serverPlayer) {

                BonusForceloadsAdder.addBonusForceloads(serverPlayer, 10);


                int bonusUpdated = BonusChecker.getBonusForceloads(serverPlayer);


                serverPlayer.sendSystemMessage(
                        Component.translatable("message.opacbonusclaims.forceloads.added",
                                serverPlayer.getName(), 10, bonusUpdated).withStyle(ChatFormatting.GREEN)
                );


                item.shrink(1);
            }
        }
    }
}