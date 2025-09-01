package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class Transfers {
	Player player = new Player();
    String update ;
	List<Transfer> transfers = new ArrayList<>();

	 
	 
	public List<Transfer> getTransfers() {
		return transfers;
	}

	public void setTransfers(List<Transfer> transfers) {
		this.transfers = transfers;
	}

	public String getUpdate() {
		return update;
	}

	public void setUpdate(String update) {
		this.update = update;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}



	 
	 
	 
	 
	
}
