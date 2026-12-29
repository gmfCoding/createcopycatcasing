package com.kruf.createcopycatcasing.compat.greate;

import com.kruf.createcopycatcasing.CreateCopycatCasing;
import com.kruf.createcopycatcasing.CreateCopycatCasingSpriteShifts;
import com.kruf.createcopycatcasing.client.CopycatEncasedModel;
import com.kruf.createcopycatcasing.compat.greate.block.CopycatEncasedTieredCogwheelBlock;
import com.kruf.createcopycatcasing.compat.greate.block.CopycatEncasedTieredShaftBlock;
import com.kruf.createcopycatcasing.compat.GreateCompat;
import com.kruf.createcopycatcasing.config.CCCStress;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedCogwheelBlock;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.ArrayList;
import java.util.List;

import static com.kruf.createcopycatcasing.CreateCopycatCasing.REGISTRATE;

public final class GreateBlockRegistry {

    public static final List<BlockEntry<CopycatEncasedTieredShaftBlock>> SHAFTS = new ArrayList<>();
    public static final List<BlockEntry<CopycatEncasedTieredCogwheelBlock>> COGWHEELS = new ArrayList<>();
    public static final List<BlockEntry<CopycatEncasedTieredCogwheelBlock>> LARGE_COGWHEELS = new ArrayList<>();
    private static boolean initialized = false;

    private GreateBlockRegistry() {}

    public static void init() {
        if (initialized)
            return;
        initialized = true;

        for (int i = 0; i < GreateCompat.TIER_NAMES.length; i++) {
            int tier = i;
            String name = GreateCompat.TIER_NAMES[i];

            SHAFTS.add(REGISTRATE
                    .block("copycat_encased_" + name + "_shaft",
                            p -> new CopycatEncasedTieredShaftBlock(p, GreateCompatImpl.material(name)))
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .forceSolidOn()
                            .sound(SoundType.METAL))
                    .properties(BlockBehaviour.Properties::dynamicShape)
                    .addLayer(() -> RenderType::solid)
                    .addLayer(() -> RenderType::cutoutMipped)
                    .addLayer(() -> RenderType::cutout)
                    .addLayer(() -> RenderType::translucent)
                    .onRegister(b -> b.setTier(tier))
                    .transform(CCCStress.setNoImpact())
                    .blockstate((c, p) -> BlockStateGen.axisBlock(c, p,
                            s -> p.models().getExistingFile(p.modLoc("block/copycat_encased_shaft/block_copycat")), true))
                    .loot((lt, b) -> lt.add(b, LootTable.lootTable()))
                    .onRegister(CreateRegistrate.blockModel(() -> CopycatEncasedModel::new))
                    .register());

            COGWHEELS.add(REGISTRATE
                    .block("copycat_encased_" + name + "_cogwheel",
                            p -> new CopycatEncasedTieredCogwheelBlock(p, false,
                                    () -> GreateCompatImpl.greateBlock(name + "_cogwheel"),
                                    GreateCompatImpl.material(name)))
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .sound(SoundType.METAL)
                            .forceSolidOn()
                            .dynamicShape())
                    .addLayer(() -> RenderType::solid)
                    .addLayer(() -> RenderType::cutoutMipped)
                    .addLayer(() -> RenderType::cutout)
                    .addLayer(() -> RenderType::translucent)
                    .onRegister(b -> b.setTier(tier))
                    .transform(CCCStress.setNoImpact())
                    .onRegister(CreateRegistrate.casingConnectivity((block, cc) -> cc.make(block, CreateCopycatCasingSpriteShifts.COPYCAT_CASING,
                            (s, f) -> f.getAxis() == s.getValue(EncasedCogwheelBlock.AXIS)
                                    && !s.getValue(f.getAxisDirection() == Direction.AxisDirection.POSITIVE ? EncasedCogwheelBlock.TOP_SHAFT
                                    : EncasedCogwheelBlock.BOTTOM_SHAFT))))
                    .blockstate((c, p) -> BlockStateGen.axisBlock(c, p, blockState -> {
                        String suffix = (blockState.getValue(EncasedCogwheelBlock.TOP_SHAFT) ? "_top" : "")
                                + (blockState.getValue(EncasedCogwheelBlock.BOTTOM_SHAFT) ? "_bottom" : "");
                        return p.models().getExistingFile(p.modLoc("block/copycat_encased_cogwheel" + suffix));
                    }, false))
                    .item().model((c, p) -> p.withExistingParent(c.getName(), p.modLoc("block/copycat_encased_cogwheel/item"))
                            .texture("casing", CreateCopycatCasing.asResource("block/copycat_casing"))
                            .texture("particle", CreateCopycatCasing.asResource("block/copycat_casing"))
                            .texture("1", new ResourceLocation("block/stripped_spruce_log_top"))
                            .texture("side", CreateCopycatCasing.asResource("block/copycat_encased_cogwheel_side")))
                    .build()
                    .loot((lt, b) -> lt.add(b, LootTable.lootTable()))
                    .onRegister(CreateRegistrate.blockModel(() -> CopycatEncasedModel::new))
                    .register());

            LARGE_COGWHEELS.add(REGISTRATE
                    .block("copycat_encased_large_" + name + "_cogwheel",
                            p -> new CopycatEncasedTieredCogwheelBlock(p, true,
                                    () -> GreateCompatImpl.greateBlock("large_" + name + "_cogwheel"),
                                    GreateCompatImpl.material(name)))
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.COLOR_GRAY)
                            .noOcclusion()
                            .sound(SoundType.METAL)
                            .forceSolidOn()
                            .dynamicShape())
                    .addLayer(() -> RenderType::solid)
                    .addLayer(() -> RenderType::cutoutMipped)
                    .addLayer(() -> RenderType::cutout)
                    .addLayer(() -> RenderType::translucent)
                    .onRegister(b -> b.setTier(tier))
                    .transform(CCCStress.setNoImpact())
                    .onRegister(CreateRegistrate.casingConnectivity((block, cc) -> cc.make(block, CreateCopycatCasingSpriteShifts.COPYCAT_CASING,
                            (s, f) -> f.getAxis() == s.getValue(EncasedCogwheelBlock.AXIS)
                                    && !s.getValue(f.getAxisDirection() == Direction.AxisDirection.POSITIVE ? EncasedCogwheelBlock.TOP_SHAFT
                                    : EncasedCogwheelBlock.BOTTOM_SHAFT))))
                    .blockstate((c, p) -> BlockStateGen.axisBlock(c, p, blockState -> {
                        String suffix = (blockState.getValue(EncasedCogwheelBlock.TOP_SHAFT) ? "_top" : "")
                                + (blockState.getValue(EncasedCogwheelBlock.BOTTOM_SHAFT) ? "_bottom" : "");
                        return p.models().getExistingFile(p.modLoc("block/copycat_encased_large_cogwheel" + suffix));
                    }, false))
                    .item().model((c, p) -> p.withExistingParent(c.getName(), p.modLoc("block/copycat_encased_large_cogwheel/item"))
                            .texture("casing", CreateCopycatCasing.asResource("block/copycat_casing"))
                            .texture("particle", CreateCopycatCasing.asResource("block/copycat_casing"))
                            .texture("1", new ResourceLocation("block/stripped_spruce_log_top"))
                            .texture("side", CreateCopycatCasing.asResource("block/copycat_encased_cogwheel_side_connected")))
                    .build()
                    .loot((lt, b) -> lt.add(b, LootTable.lootTable()))
                    .onRegister(CreateRegistrate.blockModel(() -> CopycatEncasedModel::new))
                    .register());
        }
    }

    public static Block[] getAllBlocks() {
        List<Block> blocks = new ArrayList<>();
        SHAFTS.forEach(e -> blocks.add(e.get()));
        COGWHEELS.forEach(e -> blocks.add(e.get()));
        LARGE_COGWHEELS.forEach(e -> blocks.add(e.get()));
        return blocks.toArray(new Block[0]);
    }
}