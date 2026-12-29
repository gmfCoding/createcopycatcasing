package com.kruf.createcopycatcasing.compat.greate;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.kruf.createcopycatcasing.CreateCopycatCasing;
import com.kruf.createcopycatcasing.compat.GreateCompat;
import com.kruf.createcopycatcasing.compat.greate.block.CopycatEncasedTieredCogwheelBlock;
import com.kruf.createcopycatcasing.compat.greate.block.CopycatEncasedTieredShaftBlock;
import com.simibubi.create.content.decoration.encasing.EncasingRegistry;
import electrolyte.greate.content.kinetics.simpleRelays.TieredCogwheelBlock;
import electrolyte.greate.content.kinetics.simpleRelays.TieredShaftBlock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class GreateCompatImpl {

    private GreateCompatImpl() {}

    public static void init(IEventBus modEventBus) {
        GreateBlockRegistry.init();
        GreateBlockEntityTypes.init();
        modEventBus.addListener(GreateCompatImpl::onCommonSetup);
    }

    public static Material material(String tierName) {
        Material material = GTCEuAPI.materialManager.getMaterial(tierName);
        if (material == null)
            material = GTCEuAPI.materialManager.getMaterial(GreateCompat.MOD_ID + ":" + tierName);
        return material;
    }

    public static Block greateBlock(String path) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(GreateCompat.MOD_ID, path));
    }

    public static Block[] getEncasedBlocks() {
        return GreateBlockRegistry.getAllBlocks();
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            for (int i = 0; i < GreateCompat.TIER_NAMES.length; i++) {
                String tier = GreateCompat.TIER_NAMES[i];
                if (material(tier) == null)
                    CreateCopycatCasing.LOGGER.warn("Greate compatibility: material '{}' not found", tier);
                registerVariant(greateBlock(tier + "_shaft"), GreateBlockRegistry.SHAFTS.get(i).get());
                registerVariant(greateBlock(tier + "_cogwheel"), GreateBlockRegistry.COGWHEELS.get(i).get());
                registerVariant(greateBlock("large_" + tier + "_cogwheel"), GreateBlockRegistry.LARGE_COGWHEELS.get(i).get());
            }
            CreateCopycatCasing.LOGGER.info("Greate compatibility enabled: {} copycat encased blocks, {} encasing variants for greate:steel_shaft",
                    GreateBlockRegistry.getAllBlocks().length,
                    EncasingRegistry.getVariants(greateBlock("steel_shaft")).size());
        });
    }

    private static void registerVariant(Block greateBlock, Block encasedBlock) {
        if (greateBlock == null || encasedBlock == null)
            return;
        if (greateBlock instanceof TieredShaftBlock shaft && encasedBlock instanceof CopycatEncasedTieredShaftBlock encasedShaft) {
            EncasingRegistry.addVariant(shaft, encasedShaft);
        } else if (greateBlock instanceof TieredCogwheelBlock cogwheel && encasedBlock instanceof CopycatEncasedTieredCogwheelBlock encasedCogwheel) {
            EncasingRegistry.addVariant(cogwheel, encasedCogwheel);
        }
    }
}