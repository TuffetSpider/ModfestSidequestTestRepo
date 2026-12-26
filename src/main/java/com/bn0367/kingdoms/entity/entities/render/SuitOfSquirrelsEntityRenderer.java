package com.bn0367.kingdoms.entity.entities.render;

import com.bn0367.kingdoms.Kingdoms;
import com.bn0367.kingdoms.entity.entities.SuitOfSquirrelsEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.Identifier;

public class SuitOfSquirrelsEntityRenderer extends HumanoidMobRenderer<SuitOfSquirrelsEntity, SuitOfSquirrelsEntityRenderState, SuitOfSquirrelsEntityModel> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(Kingdoms.ID,"textures/entity/suit_of_squirrels.png");

	public SuitOfSquirrelsEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new SuitOfSquirrelsEntityModel(context.bakeLayer(ModEntityModelLayers.SUIT_OF_SQUIRRELS)),0.375f);
	}

	@Override
	public SuitOfSquirrelsEntityRenderState createRenderState() {
		return new SuitOfSquirrelsEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(SuitOfSquirrelsEntityRenderState state) {
		return TEXTURE;
	}
}
