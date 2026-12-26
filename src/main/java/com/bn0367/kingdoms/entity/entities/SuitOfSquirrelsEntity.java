package com.bn0367.kingdoms.entity.entities;


import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.InventoryCarrier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;


public class SuitOfSquirrelsEntity extends Monster implements InventoryCarrier {
	private final SimpleContainer inventory = new SimpleContainer(8);
	private int ticksSinceEaten = 0;

	public SuitOfSquirrelsEntity(EntityType<SuitOfSquirrelsEntity> suitOfSquirrelsEntityEntityType, Level level) {
		super(suitOfSquirrelsEntityEntityType,level);
	}

	@Override
	public void tick(){
		++this.ticksSinceEaten;
	//	if(this.equipment.get(EquipmentSlot.OFFHAND).is(Items.SHIELD)){
	//		this.equipment.get(EquipmentSlot.OFFHAND).onUseTick(this.level(),this,1);
	//	}
		//if(this.getHealth()<10&&this.inventory.hasAnyOf(Set.of(Items.GOLDEN_APPLE))&&this.ticksSinceEaten>200){
			//this.getInventory().forEach(itemStack -> {
			//	if (itemStack.is(Items.GOLDEN_APPLE)) {
				//	ItemStack MainHandItem = this.getMainHandItem();
				//	this.equipment.set(EquipmentSlot.MAINHAND,itemStack);
				//	this.inventory.setItem(1,MainHandItem);
				//	this.level().broadcastEntityEvent(this, (byte)45);
				//	this.getMainHandItem().use(this.level(),this);
			//		this.ticksSinceEaten=0;
			//	}});
	//	}
		super.tick();

	}





	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.MAX_HEALTH, 20)
			.add(Attributes.MOVEMENT_SPEED,0.25)
			.add(Attributes.FOLLOW_RANGE,96);
	}

	@Override
	protected void registerGoals(){
		this.goalSelector.addGoal(2, new SpearUseGoal(this, 1.0, 1.0, 10.0F, 2.0F));
		this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, false));
		this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
		this.targetSelector.addGoal(1, (new HurtByTargetGoal(this, new Class[0])));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));

	}

	@Override
	public boolean canPickUpLoot() {
		return true;
	}

	protected void pickUpItem(final ServerLevel level, final ItemEntity entity) {
		InventoryCarrier.pickUpItem(level, this, this, entity);
	}

	public boolean wantsToPickUp(final ServerLevel level, final ItemStack itemStack) {
		return (itemStack.is(Items.GOLDEN_APPLE)||this.inventory.canAddItem(itemStack));
	}

	@Override
	public SimpleContainer getInventory() {
		return this.inventory;
	}
}
