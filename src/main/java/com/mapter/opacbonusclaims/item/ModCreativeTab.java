package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.OpacBonusClaims;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModCreativeTab {

    public static final ItemGroup OPAC_BONUS_CLAIMS_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.COMMON_CLAIM))
            .displayName(Text.translatable("item_group.opacbonusclaims.main"))
            .entries((context, entries) -> {
                // CLAIMS
                entries.add(ModItems.COMMON_CLAIM);
                entries.add(ModItems.UNCOMMON_CLAIM);
                entries.add(ModItems.RARE_CLAIM);
                entries.add(ModItems.EPIC_CLAIM);

                // FORCELOADS
                entries.add(ModItems.COMMON_FORCELOAD);
                entries.add(ModItems.UNCOMMON_FORCELOAD);
                entries.add(ModItems.RARE_FORCELOAD);
                entries.add(ModItems.EPIC_FORCELOAD);
            })
            .build();

    public static void registerTabs() {
        Registry.register(Registries.ITEM_GROUP,
                new Identifier(OpacBonusClaims.MODID, "opac_bonus_claims_tab"),
                OPAC_BONUS_CLAIMS_TAB);
    }
}
