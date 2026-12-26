package com.bn0367.kingdoms.entity.entities.render;

import com.bn0367.kingdoms.Kingdoms;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModEntityModelLayers {
	public static final ModelLayerLocation SUIT_OF_SQUIRRELS = createMain("suit_of_squirrels");

	private static ModelLayerLocation createMain(String name) {
		return new ModelLayerLocation(Identifier.fromNamespaceAndPath(Kingdoms.ID,"main"), "main");
	}

	public static void registerModelLayers() {
		ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.SUIT_OF_SQUIRRELS, SuitOfSquirrelsEntityModel::createBodyLayerWithCustomLeftArmsAndLegs);
	}
}

