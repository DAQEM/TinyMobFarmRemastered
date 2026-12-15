package com.daqem.tinymobfarm.fabric;

import com.daqem.knot.Knot;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.block.TinyMobFarmBlocks;
import com.daqem.tinymobfarm.client.gui.MobFarmScreen;
import com.daqem.tinymobfarm.client.render.MobFarmRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public class TinyMobFarmClientFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Knot.SCREEN_REGISTRY.bind(TinyMobFarm.MOB_FARM_CONTAINER, MobFarmScreen::new);
        Knot.BLOCK_ENTITY_RENDERER_REGISTRY.bind(TinyMobFarm.MOB_FARM_TILE_ENTITY, MobFarmRenderer::new);

        // Fabric ignores the NeoForge-only "render_type" of the block models, so the glass needs this to be see-through.
        BlockRenderLayerMap.INSTANCE.putBlocks(
                RenderType.cutout(),
                TinyMobFarmBlocks.WOODEN_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.STONE_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.IRON_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.GOLD_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.DIAMOND_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.EMERALD_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.INFERNAL_MOB_FARM_BLOCK.get(),
                TinyMobFarmBlocks.ULTIMATE_MOB_FARM_BLOCK.get()
        );
    }
}
