package com.daqem.tinymobfarm.forge;

import com.daqem.tinymobfarm.TinyMobFarm;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(TinyMobFarm.MOD_ID)
public class TinyMobFarmForge {

    public TinyMobFarmForge() {
        TinyMobFarm.init();

        // A mod has a single entry point in this version
        if (FMLEnvironment.dist == Dist.CLIENT) {
            TinyMobFarmForgeClient.init();
        }
    }
}
