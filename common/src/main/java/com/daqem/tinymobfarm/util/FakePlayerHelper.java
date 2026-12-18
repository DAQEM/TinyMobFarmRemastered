package com.daqem.tinymobfarm.util;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.daqem.knot.Knot;
import com.daqem.knot.events.EventsService;
import com.mojang.authlib.GameProfile;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class FakePlayerHelper {
	private static final GameProfile PROFILE = new GameProfile(UUID.randomUUID(), "[TinyMobFarm_DanielTheEgg]");
	// A player references its level, so weak keys would never be released. The level unload event removes them instead.
	private static final Map<ServerLevel, ServerPlayer> FAKE_PLAYERS = new HashMap<>();

	public static void registerEvent() {
		EventsService.Server.LevelLifecycle.SERVER_LEVEL_UNLOAD.register(FAKE_PLAYERS::remove);
	}

	public static ServerPlayer getPlayer(ServerLevel serverLevel) {
		return FAKE_PLAYERS.computeIfAbsent(serverLevel, level -> Knot.FAKE_PLAYER.getFakePlayer(level, PROFILE));
	}
}
