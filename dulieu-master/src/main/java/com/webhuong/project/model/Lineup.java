package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class Lineup {
	String formation ;
   Team team = new Team() ;
   
   List<StartXI> startXI = new ArrayList<>();
   List<Substitute> substitutes = new ArrayList<>();
   Coach coach = new Coach() ;
   
   
   
public List<StartXI> getStartXI() {
	return startXI;
}
public void setStartXI(List<StartXI> startXI) {
	this.startXI = startXI;
}
public String getFormation() {
	return formation;
}
public void setFormation(String formation) {
	this.formation = formation;
}
public Team getTeam() {
	return team;
}
public void setTeam(Team team) {
	this.team = team;
}

public List<Substitute> getSubstitutes() {
	return substitutes;
}
public void setSubstitutes(List<Substitute> substitutes) {
	this.substitutes = substitutes;
}
public Coach getCoach() {
	return coach;
}
public void setCoach(Coach coach) {
	this.coach = coach;
}
   
   
   
   
   
}
