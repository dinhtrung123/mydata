package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class PlayerOne {
  Player player = new Player();
  
  List<Statistics> statistics = new ArrayList<>();

public Player getPlayer() {
	return player;
}

public void setPlayer(Player player) {
	this.player = player;
}

public List<Statistics> getStatistics() {
	return statistics;
}

public void setStatistics(List<Statistics> statistics) {
	this.statistics = statistics;
}
	
	
}
