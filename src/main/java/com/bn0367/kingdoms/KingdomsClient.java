package com.bn0367.kingdoms;


import com.bn0367.kingdoms.entity.entities.ModEntityTypes;
import com.bn0367.kingdoms.entity.entities.render.ModEntityModelLayers;
import com.bn0367.kingdoms.entity.entities.render.SuitOfSquirrelsEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class KingdomsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModEntityModelLayers.registerModelLayers();
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.SUIT_OF_SQUIRRELS, SuitOfSquirrelsEntityRenderer::new);

	}
}
