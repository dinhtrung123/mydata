 package com.webhuong.project.model;

import com.webhuong.project.entity.Out;

public class Teams {
   
	
   
	Home home =  new Home();
	Away  away =  new Away() ;
	Team team = new  Team();
    Venue venue = new Venue() ;
	
    Player player = new Player();
    
    In in = new In();
    
    Out out = new Out() ;
    
    
    
	public In getIn() {
		return in;
	}
	public void setIn(In in) {
		this.in = in;
	}
	public Out getOut() {
		return out;
	}
	public void setOut(Out out) {
		this.out = out;
	}
	public Player getPlayer() {
		return player;
	}
	public void setPlayer(Player player) {
		this.player = player;
	}
	public Team getTeam() {
		return team;
	}
	public void setTeam(Team team) {
		this.team = team;
	}
	public Venue getVenue() {
		return venue;
	}
	public void setVenue(Venue venue) {
		this.venue = venue;
	}
	public Home getHome() {
		return home;
	}
	public void setHome(Home home) {
		this.home = home;
	}
	public Away getAway() {
		return away;
	}
	public void setAway(Away away) {
		this.away = away;
	}

	/**
	 * 
	 */
	public Teams() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
} 
