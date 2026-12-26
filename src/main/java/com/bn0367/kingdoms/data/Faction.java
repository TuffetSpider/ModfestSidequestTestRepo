package com.bn0367.kingdoms.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.player.Player;

public class Faction {

	private final Map<String, String> players;
	private final Map<String, Integer> ranks;
	private final String name;
	private final int id;

	public static final Codec<Faction> CODEC = RecordCodecBuilder.create(
		instance ->
			instance
				.group(
					Codec.INT.fieldOf("id").forGetter(Faction::getId),
					Codec.STRING.fieldOf("name").forGetter(Faction::getName),
					Codec.unboundedMap(Codec.STRING, Codec.STRING)
						.fieldOf("players")
						.forGetter(Faction::getPlayers),
					Codec.unboundedMap(Codec.STRING, Codec.INT)
						.fieldOf("ranks")
						.forGetter(Faction::getRanks)
				)
				.apply(instance, Faction::new)
	);

	public Faction(
		int id,
		String name,
		Map<String, String> players,
		Map<String, Integer> ranks
	) {
		this.id = id;
		this.name = name;
		this.players = players;
		this.ranks = ranks;
	}

	public int getId() {
		return id;
	}

	public Map<String, String> getPlayers() {
		return players;
	}

	public List<String> getPlayersFlat() {
		return players.values().stream().toList();
	}

	public Map<String, Integer> getRanks() {
		return ranks;
	}

	public List<String> getRanksFlat() {
		return ranks.keySet().stream().toList();
	}

	public String getName() {
		return name;
	}

	public void setPlayerRank(Player player, String rank) {
		players.put(player.getStringUUID(), rank);
	}
}
