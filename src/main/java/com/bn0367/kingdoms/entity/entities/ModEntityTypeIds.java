package com.bn0367.kingdoms.entity.entities;

import com.bn0367.kingdoms.Kingdoms;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {
	private static ResourceKey<EntityType<?>> create (String name) {
		return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Kingdoms.ID,name));
	}

	public static ResourceKey<EntityType<?>> SUIT_OF_SQUIRRELS = create("suit_of_squirrels");
}
