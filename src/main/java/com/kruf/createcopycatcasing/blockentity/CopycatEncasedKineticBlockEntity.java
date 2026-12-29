package com.kruf.createcopycatcasing.blockentity;

import com.kruf.createcopycatcasing.copycat.CopycatMaterial;
import com.kruf.createcopycatcasing.copycat.ICopycatMaterialBlockEntity;
import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity;
import com.simibubi.create.api.schematic.nbt.PartialSafeNBT;
import com.simibubi.create.api.schematic.requirement.SpecialBlockEntityItemRequirement;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.kinetics.simpleRelays.SimpleKineticBlockEntity;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Clearable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;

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
    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        copycat.write(tag);
    }
    @Override
    public void writeSafe(CompoundTag tag) {
        super.writeSafe(tag);
        copycat.writeSafe(tag);
    }

    @Override
    protected void read(CompoundTag tag, boolean clientPacket) {
        super.read(tag, clientPacket);
        boolean changed = copycat.read(tag);
        if (!changed || level == null)
            return;
        if (level.isClientSide)
            redraw();
        else if (!isVirtual())
            copycat.updateLight();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (!isVirtual())
            copycat.updateLight();
    }

    private void redraw() {
        requestModelDataUpdate();
        if (!isVirtual()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 8);
            copycat.updateLight();
        }
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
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
