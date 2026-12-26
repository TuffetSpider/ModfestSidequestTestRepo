package com.bn0367.kingdoms.entity.entities;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;


public class ModEntityTypes {
	public static final EntityType<SuitOfSquirrelsEntity> SUIT_OF_SQUIRRELS = Registry.register(BuiltInRegistries.ENTITY_TYPE,ModEntityTypeIds.SUIT_OF_SQUIRRELS, EntityType.Builder.<SuitOfSquirrelsEntity>of(SuitOfSquirrelsEntity::new,MobCategory.MONSTER).build(ModEntityTypeIds.SUIT_OF_SQUIRRELS));

	public static void initialize() {
	}
}

