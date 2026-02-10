package com.notkpc.notclown;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(NotClownMod.MOD_ID)
public class NotClownMod {
    public static final String MOD_ID = "notclown";
    private static final Logger LOGGER = LogUtils.getLogger();

    public NotClownMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}