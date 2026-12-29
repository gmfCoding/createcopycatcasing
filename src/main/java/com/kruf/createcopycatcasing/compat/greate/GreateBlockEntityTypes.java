package com.kruf.createcopycatcasing.compat.greate;

import com.kruf.createcopycatcasing.compat.greate.blockentity.CopycatEncasedTieredKineticBlockEntity;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import electrolyte.greate.content.kinetics.base.TieredShaftRenderer;
import electrolyte.greate.content.kinetics.base.TieredSingleAxisRotatingVisual;
import electrolyte.greate.content.kinetics.simpleRelays.encased.TieredEncasedCogRenderer;
import electrolyte.greate.content.kinetics.simpleRelays.encased.TieredEncasedCogVisual;
import net.minecraft.world.level.block.Block;

import java.util.List;

import static com.kruf.createcopycatcasing.CreateCopycatCasing.REGISTRATE;

public final class GreateBlockEntityTypes {

    public static BlockEntityEntry<CopycatEncasedTieredKineticBlockEntity> COPYCAT_ENCASED_TIERED_SHAFT;
    public static BlockEntityEntry<CopycatEncasedTieredKineticBlockEntity> COPYCAT_ENCASED_TIERED_COGWHEEL;
    public static BlockEntityEntry<CopycatEncasedTieredKineticBlockEntity> COPYCAT_ENCASED_TIERED_LARGE_COGWHEEL;

    private GreateBlockEntityTypes() {}

    public static void init() {
        if (COPYCAT_ENCASED_TIERED_SHAFT != null)
            return;

        COPYCAT_ENCASED_TIERED_SHAFT = REGISTRATE
                .blockEntity("copycat_encased_tiered_shaft", CopycatEncasedTieredKineticBlockEntity::new)
                .visual(() -> TieredSingleAxisRotatingVisual::shaft, false)
                .validBlocks(suppliers(GreateBlockRegistry.SHAFTS))
                .renderer(() -> TieredShaftRenderer::new)
                .register();

        COPYCAT_ENCASED_TIERED_COGWHEEL = REGISTRATE
                .blockEntity("copycat_encased_tiered_cogwheel", CopycatEncasedTieredKineticBlockEntity::new)
                .visual(() -> TieredEncasedCogVisual::small, false)
                .validBlocks(suppliers(GreateBlockRegistry.COGWHEELS))
                .renderer(() -> TieredEncasedCogRenderer::small)
                .register();

        COPYCAT_ENCASED_TIERED_LARGE_COGWHEEL = REGISTRATE
                .blockEntity("copycat_encased_tiered_large_cogwheel", CopycatEncasedTieredKineticBlockEntity::new)
                .visual(() -> TieredEncasedCogVisual::large, false)
                .validBlocks(suppliers(GreateBlockRegistry.LARGE_COGWHEELS))
                .renderer(() -> TieredEncasedCogRenderer::large)
                .register();
    }

    @SuppressWarnings("unchecked")
    private static NonNullSupplier<Block>[] suppliers(List<? extends BlockEntry<? extends Block>> entries) {
        return entries.stream()
                .map(e -> (NonNullSupplier<Block>) (NonNullSupplier<?>) e)
                .toArray(NonNullSupplier[]::new);
    }
}