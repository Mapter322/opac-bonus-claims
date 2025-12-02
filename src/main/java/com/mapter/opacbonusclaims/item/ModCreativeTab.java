package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.OpacBonusClaims;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OpacBonusClaims.MODID);

    public static final Supplier<CreativeModeTab> OPAC_BONUS_CLAIMS_TAB =
            CREATIVE_MODE_TABS.register("opac_bonus_claims_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("item_group.opacbonusclaims.main"))
                            .icon(() -> new ItemStack(ModItems.COMMON_CLAIM.get()))
                            .displayItems((params, output) -> {

                                // CLAIMS
                                output.accept(ModItems.COMMON_CLAIM.get());
                                output.accept(ModItems.UNCOMMON_CLAIM.get());
                                output.accept(ModItems.RARE_CLAIM.get());
                                output.accept(ModItems.EPIC_CLAIM.get());

                                // FORCELOADS
                                output.accept(ModItems.COMMON_FORCELOAD.get());
                                output.accept(ModItems.UNCOMMON_FORCELOAD.get());
                                output.accept(ModItems.RARE_FORCELOAD.get());
                                output.accept(ModItems.EPIC_FORCELOAD.get());
                            })
                            .build()
            );

    public static void registerTabs(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
