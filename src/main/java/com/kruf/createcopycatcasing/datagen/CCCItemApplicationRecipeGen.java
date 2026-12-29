package com.kruf.createcopycatcasing.datagen;

import com.kruf.createcopycatcasing.CreateCopycatCasing;
import com.kruf.createcopycatcasing.registry.BlockRegistry;
import com.simibubi.create.api.data.recipe.ItemApplicationRecipeGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import net.minecraft.data.PackOutput;

public class CCCItemApplicationRecipeGen extends ItemApplicationRecipeGen {
    GeneratedRecipe COPYCAT = woodCasingTag("copycat", ()-> CommonMetal.ZINC.ingots, BlockRegistry.COPYCAT_CASING::get);
    public CCCItemApplicationRecipeGen(PackOutput output) {
        super(output, CreateCopycatCasing.MOD_ID);
    }
}
