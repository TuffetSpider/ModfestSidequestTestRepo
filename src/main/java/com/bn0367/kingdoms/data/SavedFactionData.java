package com.bn0367.kingdoms.data;

import com.bn0367.kingdoms.Kingdoms;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class SavedFactionData extends SavedData {

	private List<Faction> factions = new ArrayList<>();

	private static final Codec<SavedFactionData> CODEC = Codec.unboundedMap(
		Codec.INT,
		Faction.CODEC
	).xmap(SavedFactionData::new, SavedFactionData::getMapFactions);

	private static final SavedDataType<SavedFactionData> TYPE =
		new SavedDataType<SavedFactionData>(
			Kingdoms.id("factions"),
			SavedFactionData::new,
			CODEC,
			null
		);

	public SavedFactionData() {}

	public SavedFactionData(Map<Integer, Faction> factions) {
		this.factions = (List<Faction>) factions.values();
	}

	public Faction getPlayerFaction(Player player) {
		// inefficient but who cares
		for (Faction faction : factions) {
			if (
				faction
					.getPlayersFlat()
					.stream()
					.anyMatch(p -> p.equalsIgnoreCase(player.getStringUUID()))
			) {
				return faction;
			}
		}
		return null;
	}

	public boolean setPlayerFaction(Player player, int factionId, String rank) {
		var maybeFaction = factions
			.stream()
			.filter(f -> f.getId() == factionId)
			.findFirst();

		if (maybeFaction.isEmpty()) {
			return false;
		}

		var faction = maybeFaction.get();
		var index = factions.indexOf(faction);

		if (
			faction.getPlayersFlat().contains(player.getStringUUID()) ||
			!faction.getRanks().keySet().contains(rank)
		) {
			return false;
		}

		faction.setPlayerRank(player, rank);
		factions.set(index, faction);
		setDirty();
		return true;
	}

	public List<Faction> getFactions() {
		return factions;
	}

	public Map<Integer, Faction> getMapFactions() {
		var map = new HashMap<Integer, Faction>();
		for (Faction faction : factions) {
			map.put(faction.getId(), faction);
		}
		return map;
	}

	public static SavedFactionData getFactionData(MinecraftServer server) {
		return server.getDataStorage().computeIfAbsent(TYPE);
	}
}
