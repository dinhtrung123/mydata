package com.webhuong.project.model;

public class Transfer {
   private String date ;
   private String type ;
   Teams teams = new Teams() ;
   
   
   
   
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public Teams getTeams() {
	return teams;
}
public void setTeams(Teams teams) {
	this.teams = teams;
}
   
   
   
}
