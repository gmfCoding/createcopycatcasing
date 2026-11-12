package com.kruf.createcopycatcasing.blockentity;

import com.kruf.createcopycatcasing.block.CopycatEncasedCogwheelBlock;
import com.kruf.createcopycatcasing.client.CopycatModelProperties;
import com.kruf.createcopycatcasing.compat.bnb.BnbCompat;
import com.kruf.createcopycatcasing.copycat.CopycatMaterial;
import com.kruf.createcopycatcasing.copycat.ICopycatMaterialBlockEntity;
import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity;
import com.simibubi.create.api.schematic.nbt.PartialSafeNBT;
import com.simibubi.create.api.schematic.requirement.SpecialBlockEntityItemRequirement;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.SimpleKineticBlockEntity;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.Clearable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.common.world.AuxiliaryLightManager;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CopycatEncasedKineticBlockEntity extends SimpleKineticBlockEntity implements ICopycatMaterialBlockEntity, SpecialBlockEntityItemRequirement, PartialSafeNBT, TransformableBlockEntity, Clearable {
    private final CopycatMaterial copycat = new CopycatMaterial(this);
    public CopycatEncasedKineticBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);
    }
    public BlockState getMaterial()                           { return copycat.get(); }
    public ItemStack getConsumedItem()                        { return copycat.getConsumedItem(); }
    public boolean hasMaterial()                              { return copycat.has(); }
    public void setMaterial(BlockState state, ItemStack item) { copycat.set(state, item); }
    public void setMaterial(BlockState state)                 { copycat.set(state); }
    public void clearMaterial()                               { copycat.clear(); }
    public void setConsumedItem(ItemStack item)               { copycat.setConsumedItem(item); }
    public boolean canCycle()                                 { return copycat.canCycle(); }
    public boolean cycleMaterial()                            { return copycat.cycle(); }
    @Override
    public ModelData getModelData() {
        return copycat.modelData();
    }


    @Override
    public CopycatMaterial getCopycatMaterial() {
        return copycat;
    }
    @Override
    protected void write(CompoundTag tag, HolderLookup.Provider regs, boolean clientPacket) {
        super.write(tag, regs, clientPacket);
        copycat.write(tag, regs);
    }
    @Override
    public void writeSafe(CompoundTag tag, HolderLookup.Provider registries) {
        super.writeSafe(tag, registries);
        copycat.writeSafe(tag, registries);
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider regs, boolean clientPacket) {
        super.read(tag, regs, clientPacket);
        boolean changed = copycat.read(tag, regs);
        if (!changed || level == null)
            return;
        if (level.isClientSide)
            redraw();
        else if (!isVirtual())
            copycat.applyLight();
    }

    @Override
    public void onLoad() {
        super.onLoad();
//        updateLighting();
        if(!isVirtual())
            copycat.applyLight();
    }

    private void redraw() {
        requestModelDataUpdate();
        if (!isVirtual()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 8);
            copycat.applyLight();
        }
    }
    private void updateLighting(){
        BlockPos pos = getBlockPos();
        AuxiliaryLightManager lightManager = level.getAuxLightManager(pos);
        if(lightManager != null)
            lightManager.setLightAt(pos, getMaterial().getLightEmission(level, pos));
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
        if (getBlockState().getBlock() instanceof CopycatEncasedCogwheelBlock && BnbCompat.isLoaded())
            BnbCompat.addCogwheelMaterial(this, behaviours);
    }

    @Override
    public void transform(BlockEntity blockEntity, StructureTransform transform) {
        if(copycat.has())
            copycat.set(transform.apply(copycat.get()));
    }

    @Override
    public void clearContent() {
        copycat.clear();
    }

    @Override
    public ItemRequirement getRequiredItems(BlockState state) {
        if (!copycat.has())
            return ItemRequirement.NONE;
        ItemStack item = copycat.getConsumedItem().isEmpty()
                ? new ItemStack(copycat.get().getBlock())
                : copycat.getConsumedItem().copyWithCount(1);
        return new ItemRequirement(ItemRequirement.ItemUseType.CONSUME, item);
    }
}
