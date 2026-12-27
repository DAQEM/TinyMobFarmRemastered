package com.daqem.tinymobfarm.fabric;

import com.daqem.tinymobfarm.client.TinyMobFarmClient;
import net.fabricmc.api.ClientModInitializer;

public class TinyMobFarmClientFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        TinyMobFarmClient.init();
    }
}
