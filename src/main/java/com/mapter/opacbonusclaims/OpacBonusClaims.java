package com.mapter.opacbonusclaims;

import com.mapter.opacbonusclaims.command.BonusClaimsCommand;
import com.mapter.opacbonusclaims.command.BonusForceloadsCommand;
import com.mapter.opacbonusclaims.item.ItemUseClaim;
import com.mapter.opacbonusclaims.item.ItemUseForceload;
import com.mapter.opacbonusclaims.item.ModCreativeTab;
import com.mapter.opacbonusclaims.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;

public class OpacBonusClaims implements ModInitializer {

    public static final String MODID = "opacbonusclaims";

    @Override
    public void onInitialize() {
        ModItems.registerItems();
        ModCreativeTab.registerTabs();

        // Register item use events
        UseItemCallback.EVENT.register(ItemUseClaim::onUseItem);
        UseItemCallback.EVENT.register(ItemUseForceload::onUseItem);

        // Register commands
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            BonusClaimsCommand.register(dispatcher);
            BonusForceloadsCommand.register(dispatcher);
        });
    }
}
