package com.webhuong.project.model;

public class Colors {
    PlayerColors player = new PlayerColors() ;
    GoalKeeper goalkeeper = new GoalKeeper() ;
	public PlayerColors getPlayer() {
		return player;
	}
	public void setPlayer(PlayerColors player) {
		this.player = player;
	}
	public GoalKeeper getGoalkeeper() {
		return goalkeeper;
	}
	public void setGoalkeeper(GoalKeeper goalkeeper) {
		this.goalkeeper = goalkeeper;
	}
    
    
    
}
