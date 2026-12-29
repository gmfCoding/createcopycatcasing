package com.kruf.createcopycatcasing.datagen;

import com.kruf.createcopycatcasing.CreateCopycatCasing;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateCopycatCasing.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CCCDataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        gen.addProvider(event.includeServer(), new CCCItemApplicationRecipeGen(output));
    }
}
