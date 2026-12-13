package com.daqem.tinymobfarm.fabric;

import com.daqem.knot.Knot;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.client.gui.MobFarmScreen;
import com.daqem.tinymobfarm.client.render.MobFarmRenderer;
import net.fabricmc.api.ClientModInitializer;

public class TinyMobFarmClientFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Knot.SCREEN_REGISTRY.bind(TinyMobFarm.MOB_FARM_CONTAINER, MobFarmScreen::new);
        Knot.BLOCK_ENTITY_RENDERER_REGISTRY.bind(TinyMobFarm.MOB_FARM_TILE_ENTITY, MobFarmRenderer::new);
    }
}
