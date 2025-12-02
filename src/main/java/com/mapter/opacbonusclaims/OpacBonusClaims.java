package com.mapter.opacbonusclaims;

import com.mapter.opacbonusclaims.item.ModCreativeTab;
import com.mapter.opacbonusclaims.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(OpacBonusClaims.MODID)
public class OpacBonusClaims {
    public static final String MODID = "opacbonusclaims";


    public OpacBonusClaims(IEventBus modBus) {
        ModItems.registerItems(modBus);
        ModCreativeTab.registerTabs(modBus);
    }
}
