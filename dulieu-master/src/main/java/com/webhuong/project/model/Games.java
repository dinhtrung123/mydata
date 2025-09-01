package com.webhuong.project.model;

public class Games {
  Integer minutes ;
  Integer number ;
  
  String position ;
  
  String rating ;
  
  boolean captain ;
  boolean substitute ;
  Integer appearences ;
  
  Integer lineups ;
  
public Integer getAppearences() {
	return appearences;
}
public void setAppearences(Integer appearences) {
	this.appearences = appearences;
}
public Integer getLineups() {
	return lineups;
}
public void setLineups(Integer lineups) {
	this.lineups = lineups;
}
public Integer getMinutes() {
	return minutes;
}
public void setMinutes(Integer minutes) {
	this.minutes = minutes;
}
public Integer getNumber() {
	return number;
}
public void setNumber(Integer number) {
	this.number = number;
}
public String getPosition() {
	return position;
}
public void setPosition(String position) {
	this.position = position;
}
public String getRating() {
	return rating;
}
public void setRating(String rating) {
	this.rating = rating;
}
public boolean isCaptain() {
	return captain;
}
public void setCaptain(boolean captain) {
	this.captain = captain;
}
public boolean isSubstitute() {
	return substitute;
}
public void setSubstitute(boolean substitute) {
	this.substitute = substitute;
}
  
  
  
}
