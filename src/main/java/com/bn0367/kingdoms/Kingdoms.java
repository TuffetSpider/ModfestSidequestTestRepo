package com.bn0367.kingdoms;

import com.bn0367.kingdoms.data.SavedFactionData;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageDecoratorEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Kingdoms implements ModInitializer {

	public static final String ID = "kingdoms";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		//LOGGER.info("[Mod ID] pretty pink princess ponies prancing perpendicular");

		ServerMessageDecoratorEvent.EVENT.register(
			ServerMessageDecoratorEvent.CONTENT_PHASE,
			(sender, message) -> {
				MinecraftServer server = sender.level().getServer();

				if (server == null) {
					return message;
				}

				SavedFactionData factionData = SavedFactionData.getFactionData(
					server
				);
				var faction = factionData.getPlayerFaction(sender);

				var factionString = "NO FACTION";
				if (faction != null) {
					factionString = faction.getName();
				}

				var component = Component.literal(
					"[" + factionString + "] "
				).withStyle(s -> s.withColor(0x123456));

				return component.append(
					message.copy().withStyle(s -> s.withColor(0xffffff))
				);
			}
		);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
