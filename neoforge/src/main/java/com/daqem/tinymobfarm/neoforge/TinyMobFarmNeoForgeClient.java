package com.daqem.tinymobfarm.neoforge;

import com.daqem.knot.Knot;
import com.daqem.tinymobfarm.TinyMobFarm;
import com.daqem.tinymobfarm.client.gui.MobFarmScreen;
import com.daqem.tinymobfarm.client.render.MobFarmRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = TinyMobFarm.MOD_ID, dist = Dist.CLIENT)
public class TinyMobFarmNeoForgeClient {

    public TinyMobFarmNeoForgeClient() {
        Knot.SCREEN_REGISTRY.bind(TinyMobFarm.MOB_FARM_CONTAINER, MobFarmScreen::new);
        Knot.BLOCK_ENTITY_RENDERER_REGISTRY.bind(TinyMobFarm.MOB_FARM_TILE_ENTITY, MobFarmRenderer::new);
    }
}
