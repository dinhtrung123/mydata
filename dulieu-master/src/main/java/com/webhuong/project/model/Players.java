package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class Players {
   Team team = new Team() ;
   
   List<PlayerOne> players = new ArrayList<>();
  
   
public List<PlayerOne> getPlayers() {
	return players;
}

public void setPlayers(List<PlayerOne> players) {
	this.players = players;
}

public Team getTeam() {
	return team;
}

public void setTeam(Team team) {
	this.team = team;
}

   
}
