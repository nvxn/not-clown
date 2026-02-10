package com.notkpc.notclown;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MimeClownRenderer extends HumanoidMobRenderer<MimeClownEntity, HumanoidModel<MimeClownEntity>> {

    public MimeClownRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(MimeClownEntity entity) {
        return new ResourceLocation("notclown:textures/entity/mime_clown.png");
    }
}