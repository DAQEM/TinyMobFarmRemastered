package com.daqem.tinymobfarm.forge;

import com.daqem.knot.Knot;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.client.gui.MobFarmScreen;
import com.daqem.tinymobfarm.client.render.MobFarmRenderer;

final class TinyMobFarmForgeClient {

    private TinyMobFarmForgeClient() {
    }

    static void init() {
        Knot.SCREEN_REGISTRY.bind(TinyMobFarm.MOB_FARM_CONTAINER, MobFarmScreen::new);
        Knot.BLOCK_ENTITY_RENDERER_REGISTRY.bind(TinyMobFarm.MOB_FARM_TILE_ENTITY, MobFarmRenderer::new);
    }
}
