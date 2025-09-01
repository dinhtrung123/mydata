package com.webhuong.project.model;

public class Event {
	
	String type ;
	String detail ;
	String comments ;
	
    Time time = new Time();
    
    Team team = new Team() ;
    Player player = new Player() ;
    Assist assist =  new Assist();
    
    
    
	/**
	 * @param type
	 * @param detail
	 * @param comments
	 * @param time
	 * @param team
	 * @param player
	 * @param assist
	 */
    
	public Event(String type, String detail, String comments, Time time, Team team, Player player, Assist assist) {
		super();
		this.type = type;
		this.detail = detail;
		this.comments = comments;
		this.time = time;
		this.team = team;
		this.player = player;
		this.assist = assist;
	}
	/**
	 * 
	 */
	public Event() {
		super();
	}
	@Override
	public String toString() {
		return "Event [type=" + type + ", detail=" + detail + ", comments=" + comments + ", time=" + time + ", team="
				+ team + ", player=" + player + ", assist=" + assist + "]";
	}
	public Assist getAssist() {
		return assist;
	}
	public void setAssist(Assist assist) {
		this.assist = assist;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDetail() {
		return detail;
	}
	public void setDetail(String detail) {
		this.detail = detail;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public Time getTime() {
		return time;
	}
	public void setTime(Time time) {
		this.time = time;
	}
	public Team getTeam() {
		return team;
	}
	public void setTeam(Team team) {
		this.team = team;
	}
	public Player getPlayer() {
		return player;
	}
	public void setPlayer(Player player) {
		this.player = player;
	}
    
    
    
}
