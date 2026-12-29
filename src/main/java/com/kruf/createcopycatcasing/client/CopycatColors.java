package com.kruf.createcopycatcasing.client;

import com.kruf.createcopycatcasing.CreateCopycatCasing;
import com.kruf.createcopycatcasing.compat.GreateCompat;
import com.kruf.createcopycatcasing.copycat.ICopycatEncasedBlock;
import com.kruf.createcopycatcasing.registry.BlockRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = CreateCopycatCasing.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CopycatColors {

    @SubscribeEvent
    public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> {
            if (level == null || pos == null)
                return -1;
            BlockState mat = ICopycatEncasedBlock.getMaterial(level, pos);
            if (mat.isAir())
                return -1;
            return Minecraft.getInstance().getBlockColors().getColor(mat, level, pos, tintIndex);
        },
                coloredBlocks());

    }

    private static Block[] coloredBlocks() {
        List<Block> blocks = new ArrayList<>(List.of(
                BlockRegistry.COPYCAT_ENCASED_SHAFT.get(),
                BlockRegistry.COPYCAT_ENCASED_COGWHEEL.get(),
                BlockRegistry.COPYCAT_ENCASED_LARGE_COGWHEEL.get(),
                BlockRegistry.COPYCAT_ENCASED_FLUID_PIPE.get()));
        blocks.addAll(List.of(GreateCompat.getEncasedBlocks()));
        return blocks.toArray(new Block[0]);
    }
}
