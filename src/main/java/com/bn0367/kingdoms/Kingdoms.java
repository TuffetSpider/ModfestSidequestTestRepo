package com.bn0367.kingdoms;

import com.bn0367.kingdoms.entity.entities.ModEntityTypes;
import com.bn0367.kingdoms.entity.entities.SuitOfSquirrelsEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Kingdoms implements ModInitializer {
	public static final String ID = "kingdoms";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		ModEntityTypes.initialize();
		FabricDefaultAttributeRegistry.register(ModEntityTypes.SUIT_OF_SQUIRRELS, SuitOfSquirrelsEntity.createAttributes());
	}
}
