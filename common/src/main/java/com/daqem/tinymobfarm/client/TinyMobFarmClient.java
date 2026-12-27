package com.daqem.tinymobfarm.client;

import com.daqem.knot.Knot;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.block.TinyMobFarmBlocks;
import com.daqem.tinymobfarm.client.gui.MobFarmScreen;
import com.daqem.tinymobfarm.client.render.MobFarmRenderer;
import net.minecraft.client.renderer.RenderType;

public final class TinyMobFarmClient {

    public static void init() {
        Knot.SCREEN_REGISTRY.bind(TinyMobFarm.MOB_FARM_CONTAINER, MobFarmScreen::new);
        Knot.BLOCK_ENTITY_RENDERER_REGISTRY.bind(TinyMobFarm.MOB_FARM_TILE_ENTITY, MobFarmRenderer::new);

        Knot.RENDER_TYPE_REGISTRY.register(
                RenderType.cutout(),
                TinyMobFarmBlocks.WOODEN_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.STONE_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.IRON_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.GOLD_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.DIAMOND_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.EMERALD_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.INFERNAL_MOB_FARM_BLOCK,
                TinyMobFarmBlocks.ULTIMATE_MOB_FARM_BLOCK
        );
    }
}
