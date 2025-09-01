package com.webhuong.project.model;

public class League {
   Long id ;
   String name ;
   String country ;
   String  logo ;
   String flag ;
   Integer season ;
   String round ;
   String type ;
   

   
   
   
public Integer getSeason() {
	return season;
}
public void setSeason(Integer season) {
	this.season = season;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
/**
 * 
 */
public League() {
	super();
	// TODO Auto-generated constructor stub
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCountry() {
	return country;
}
public void setCountry(String country) {
	this.country = country;
}
public String getLogo() {
	return logo;
}
public void setLogo(String logo) {
	this.logo = logo;
}
public String getFlag() {
	return flag;
}
public void setFlag(String flag) {
	this.flag = flag;
}

public String getRound() {
	return round;
}
public void setRound(String round) {
	this.round = round;
}
   
}
