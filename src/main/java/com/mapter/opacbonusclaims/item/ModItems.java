package com.mapter.opacbonusclaims.item;

import com.mapter.opacbonusclaims.OpacBonusClaims;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;

import java.util.function.Supplier;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, OpacBonusClaims.MODID);

    // BONUS CLAIMS
    public static final Supplier<Item> COMMON_CLAIM = ITEMS.register(
            "common_claim",
            () -> new Item(new Item.Properties().rarity(Rarity.COMMON))
    );

    public static final Supplier<Item> UNCOMMON_CLAIM = ITEMS.register(
            "uncommon_claim",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON))
    );

    public static final Supplier<Item> RARE_CLAIM = ITEMS.register(
            "rare_claim",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE))
    );

    public static final Supplier<Item> EPIC_CLAIM = ITEMS.register(
            "epic_claim",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC))
    );

    // BONUS FORCELOADS
    public static final Supplier<Item> COMMON_FORCELOAD = ITEMS.register(
            "common_forceload",
            () -> new Item(new Item.Properties().rarity(Rarity.COMMON))
    );

    public static final Supplier<Item> UNCOMMON_FORCELOAD = ITEMS.register(
            "uncommon_forceload",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON))
    );

    public static final Supplier<Item> RARE_FORCELOAD = ITEMS.register(
            "rare_forceload",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE))
    );

    public static final Supplier<Item> EPIC_FORCELOAD = ITEMS.register(
            "epic_forceload",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC))
    );

    public static void registerItems(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
