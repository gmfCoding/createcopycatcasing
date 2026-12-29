package com.kruf.createcopycatcasing;

import com.kruf.createcopycatcasing.compat.GreateCompat;
import com.kruf.createcopycatcasing.datagen.CCCBlockTags;
import com.kruf.createcopycatcasing.ponder.CCCPonderPlugin;
import com.kruf.createcopycatcasing.registry.BlockEntityTypes;
import com.kruf.createcopycatcasing.registry.BlockRegistry;
import com.kruf.createcopycatcasing.registry.CreativeTabs;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.providers.ProviderType;
import net.createmod.catnip.lang.FontHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(CreateCopycatCasing.MOD_ID)
public class CreateCopycatCasing {
    public static final String MOD_ID = "createcopycatcasing";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MOD_ID)
            .defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
            .setTooltipModifierFactory(item ->
                    new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                            .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
            );

    public CreateCopycatCasing() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);

        REGISTRATE.registerEventListeners(modEventBus);

        REGISTRATE.addDataGenerator(ProviderType.LANG, provider -> {
            PonderIndex.addPlugin(new CCCPonderPlugin());
            PonderIndex.getLangAccess().provideLang(MOD_ID, provider::add);
        });
        REGISTRATE.addDataGenerator(ProviderType.BLOCK_TAGS, CCCBlockTags::addOptionalGreateTags);

        CreativeTabs.register(modEventBus);
        BlockEntityTypes.register();
        BlockRegistry.register();

        // Optional Greate (GregTech addon for Create) compatibility
        GreateCompat.init(modEventBus);
    }

    public static ResourceLocation asResource(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }
}
