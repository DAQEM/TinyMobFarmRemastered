package com.daqem.tinymobfarm.client.render;

import com.daqem.tinymobfarm.block.MobFarmBlock;
import com.daqem.tinymobfarm.blockentity.MobFarmBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class MobFarmRenderer implements BlockEntityRenderer<MobFarmBlockEntity> {
    private final EntityRenderDispatcher entityRenderer;

    public MobFarmRenderer(BlockEntityRendererProvider.Context context) {
        this.entityRenderer = context.getEntityRenderer();
    }

    @Override
    public void render(
            @NotNull MobFarmBlockEntity mobFarmBlockEntity,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource bufferSource,
            int packedLight,
            int packedOverlay
    ) {
        Entity entity = mobFarmBlockEntity.getLivingEntity();
        if (mobFarmBlockEntity.getLevel() != null && entity != null) {
            float angle = mobFarmBlockEntity.getBlockState().getValue(MobFarmBlock.FACING).toYRot();
            renderEntityInMobFarm(partialTick, poseStack, bufferSource, packedLight, entity, this.entityRenderer, getScale(entity), angle);
        }
    }

    private static float getScale(Entity entity) {
        float scale = 0.53125F;
        float size = Math.max(entity.getBbWidth() * 1.8F, entity.getBbHeight());
        return size > 1.0F ? scale / size : scale;
    }

    private static void renderEntityInMobFarm(
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            Entity entity,
            EntityRenderDispatcher entityRenderDispatcher,
            float scale,
            float angle
    ) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.126F, 0.5F);
        poseStack.scale(scale, scale, scale);
        poseStack.mulPose(Axis.YP.rotationDegrees(-angle));
        entityRenderDispatcher.render(entity, 0.0, 0.0, 0.0, 0.0F, partialTick, poseStack, bufferSource, packedLight);
        poseStack.popPose();
    }
}
