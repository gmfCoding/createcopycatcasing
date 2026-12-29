package com.kruf.createcopycatcasing.datagen;

import com.kruf.createcopycatcasing.CreateCopycatCasing;
import com.kruf.createcopycatcasing.compat.GreateCompat;
import com.simibubi.create.AllTags;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

/**
 * The Greate compat blocks only exist when Greate is installed, so they are added to the block
 * tags as optional entries. Required entries would make the whole tag fail to load without Greate.
 */
public final class CCCBlockTags {

    private CCCBlockTags() {}

    public static void addOptionalGreateTags(RegistrateTagsProvider<Block> provider) {
        TagsProvider.TagAppender<Block> pickaxe = provider.addTag(BlockTags.MINEABLE_WITH_PICKAXE);
        TagsProvider.TagAppender<Block> axe = provider.addTag(BlockTags.MINEABLE_WITH_AXE);
        TagsProvider.TagAppender<Block> copycatDeny = provider.addTag(AllTags.AllBlockTags.COPYCAT_DENY.tag);

        for (String tier : GreateCompat.TIER_NAMES) {
            ResourceLocation shaft = CreateCopycatCasing.asResource("copycat_encased_" + tier + "_shaft");
            ResourceLocation cogwheel = CreateCopycatCasing.asResource("copycat_encased_" + tier + "_cogwheel");
            ResourceLocation largeCogwheel = CreateCopycatCasing.asResource("copycat_encased_large_" + tier + "_cogwheel");

            pickaxe.addOptional(shaft).addOptional(cogwheel).addOptional(largeCogwheel);
            axe.addOptional(shaft).addOptional(cogwheel).addOptional(largeCogwheel);
            copycatDeny.addOptional(shaft);
        }
    }
}
