package com.bn0367.kingdoms.entity.entities.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;


	@Environment(EnvType.CLIENT)
	public class SuitOfSquirrelsEntityModel extends HumanoidModel<SuitOfSquirrelsEntityRenderState> {
		public SuitOfSquirrelsEntityModel(final ModelPart root) {
			super(root);
		}


		public static LayerDefinition createBodyLayerWithCustomLeftArmsAndLegs() {
			MeshDefinition mesh = createMesh(CubeDeformation.NONE, 0.0F);
			PartDefinition root = mesh.getRoot();
			root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, CubeDeformation.NONE), PartPose.offset(5.0F, 2.0F, 0.0F));
			root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, CubeDeformation.NONE), PartPose.offset(1.9F, 12.0F, 0.0F));
			return LayerDefinition.create(mesh, 64, 64);
		}
	}


