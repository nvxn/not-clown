package com.notkpc.notclown;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "notclown");

    public static final RegistryObject<EntityType<MimeClownEntity>> MIME_CLOWN =
            ENTITIES.register("mime_clown",
                    () -> EntityType.Builder.of(MimeClownEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.95f)
                            .build("mime_clown"));

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}