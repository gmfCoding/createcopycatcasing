package com.kruf.createcopycatcasing.compat.greate.block;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.kruf.createcopycatcasing.compat.greate.GreateBlockEntityTypes;
import com.kruf.createcopycatcasing.copycat.ICopycatEncasedBlock;
import com.kruf.createcopycatcasing.registry.BlockRegistry;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import electrolyte.greate.content.kinetics.simpleRelays.encased.TieredEncasedShaftBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CopycatEncasedTieredShaftBlock extends TieredEncasedShaftBlock implements ICopycatEncasedBlock {

    public CopycatEncasedTieredShaftBlock(Properties properties, Material material) {
        super(properties, material, BlockRegistry.COPYCAT_CASING::get);
    }

    @Override
    public BlockEntityType<? extends KineticBlockEntity> getBlockEntityType() {
        return GreateBlockEntityTypes.COPYCAT_ENCASED_TIERED_SHAFT.get();
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand, BlockHitResult hit) {
        InteractionResult r = copycatUseItemOn(player.getItemInHand(hand), level, pos, player);
        return r != null ? r : super.use(state, level, pos, player, hand, hit);
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext ctx) {
        InteractionResult r = copycatOnWrenched(ctx);
        return r != null ? r : super.onWrenched(state, ctx);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        copycatOnRemove(state, level, pos, newState, moved);
        super.onRemove(state, level, pos, newState, moved);
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        copycatPlayerWillDestroy(level, pos, player);
        super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public ItemStack getInnerCloneItem(BlockState state, HitResult target) {
        if (target instanceof BlockHitResult hit && hit.getDirection().getAxis() == getRotationAxis(state)) {
            Block shaft = getShaft();
            return shaft == null ? ItemStack.EMPTY : shaft.asItem().getDefaultInstance();
        }
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        return copycatCloneItemStack(state, target, level, pos, player);
    }

    // Drops are handled in code, a loot table would reference greate items and fail to parse without Greate.
    @Override
    @SuppressWarnings("deprecation")
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        Block shaft = getShaft();
        return shaft == null ? super.getDrops(state, params) : List.of(new ItemStack(shaft));
    }

    @Override
    public BlockState getAppearance(BlockState state, BlockAndTintGetter level, BlockPos pos, Direction side,
                                    @Nullable BlockState queryState, @Nullable BlockPos queryPos) {
        return copycatAppearance(state, level, pos);
    }

    @Override
    public boolean supportsExternalFaceHiding(BlockState state) {
        return true;
    }

    @Override
    public boolean hidesNeighborFace(BlockGetter level, BlockPos pos, BlockState state,
                                     BlockState neighborState, Direction dir) {
        return copycatHidesNeighborFace(level, pos, neighborState, dir);
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return copycatLightBlock(level, pos);
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return copycatPropagatesSkylightDown(level, pos);
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return copycatShadeBrightness(level, pos);
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return copycatGetLightEmission(state, level, pos);
    }

    @Override
    public ItemRequirement getRequiredItems(BlockState state, BlockEntity be) {
        Block shaft = getShaft();
        return copycatRequiredItems(shaft == null ? state : shaft.defaultBlockState());
    }
}