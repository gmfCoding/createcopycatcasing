package com.kruf.createcopycatcasing.compat;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;

public final class GreateCompat {
    public static final String MOD_ID = "greate";
    private static final String IMPL_CLASS = "com.kruf.createcopycatcasing.compat.greate.GreateCompatImpl";

    /** Material tiers of Greate's kinetic blocks, ordered by tier index. Kept free of Greate types. */
    public static final String[] TIER_NAMES = {
            "andesite_alloy",
            "steel",
            "aluminium",
            "stainless_steel",
            "titanium",
            "tungsten_steel",
            "rhodium_plated_palladium",
            "naquadah_alloy",
            "darmstadtium",
            "neutronium"
    };

    private static Class<?> implClass;
    private static Block[] encasedBlocks;

    private GreateCompat() {}

    public static boolean isLoaded() {
        return ModList.get().isLoaded(MOD_ID);
    }

    public static void init(IEventBus modEventBus) {
        if (!isLoaded())
            return;
        try {
            impl().getMethod("init", IEventBus.class).invoke(null, modEventBus);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to initialize Greate compatibility", e);
        }
    }

    public static Block[] getEncasedBlocks() {
        if (encasedBlocks != null)
            return encasedBlocks;
        if (!isLoaded())
            return encasedBlocks = new Block[0];
        try {
            // Resolved lazily, the blocks only exist in the registry after mod construction
            encasedBlocks = (Block[]) impl().getMethod("getEncasedBlocks").invoke(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to initialize Greate compatibility", e);
        }
        return encasedBlocks;
    }

    private static Class<?> impl() throws ClassNotFoundException {
        if (implClass == null)
            implClass = Class.forName(IMPL_CLASS);
        return implClass;
    }
}