package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.OpacBonusClaims;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {

    // BONUS CLAIMS
    public static final Item COMMON_CLAIM = new Item(new Item.Settings().rarity(Rarity.COMMON));
    public static final Item UNCOMMON_CLAIM = new Item(new Item.Settings().rarity(Rarity.UNCOMMON));
    public static final Item RARE_CLAIM = new Item(new Item.Settings().rarity(Rarity.RARE));
    public static final Item EPIC_CLAIM = new Item(new Item.Settings().rarity(Rarity.EPIC));

    // BONUS FORCELOADS
    public static final Item COMMON_FORCELOAD = new Item(new Item.Settings().rarity(Rarity.COMMON));
    public static final Item UNCOMMON_FORCELOAD = new Item(new Item.Settings().rarity(Rarity.UNCOMMON));
    public static final Item RARE_FORCELOAD = new Item(new Item.Settings().rarity(Rarity.RARE));
    public static final Item EPIC_FORCELOAD = new Item(new Item.Settings().rarity(Rarity.EPIC));

    public static void registerItems() {
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "common_claim"), COMMON_CLAIM);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "uncommon_claim"), UNCOMMON_CLAIM);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "rare_claim"), RARE_CLAIM);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "epic_claim"), EPIC_CLAIM);

        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "common_forceload"), COMMON_FORCELOAD);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "uncommon_forceload"), UNCOMMON_FORCELOAD);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "rare_forceload"), RARE_FORCELOAD);
        Registry.register(Registries.ITEM, new Identifier(OpacBonusClaims.MODID, "epic_forceload"), EPIC_FORCELOAD);
    }
}
