package com.daqem.tinymobfarm.forge;

import com.daqem.knot.api.platform.Platform;
import com.daqem.tinymobfarm.client.TinyMobFarmClient;
import com.daqem.tinymobfarm.TinyMobFarm;
import net.minecraftforge.fml.common.Mod;

@Mod(TinyMobFarm.MOD_ID)
public class TinyMobFarmForge {

    public TinyMobFarmForge() {
        TinyMobFarm.init();

        Platform.INFO.executeOnPhysicalClient(() -> TinyMobFarmClient::init);
    }
}
