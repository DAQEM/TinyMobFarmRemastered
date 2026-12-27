package com.daqem.tinymobfarm.neoforge;

import com.daqem.tinymobfarm.client.TinyMobFarmClient;
import com.daqem.tinymobfarm.TinyMobFarm;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = TinyMobFarm.MOD_ID, dist = Dist.CLIENT)
public class TinyMobFarmNeoForgeClient {

    public TinyMobFarmNeoForgeClient() {
        TinyMobFarmClient.init();
    }
}
