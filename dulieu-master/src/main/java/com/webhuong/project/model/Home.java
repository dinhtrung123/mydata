package com.webhuong.project.model;

public class Home {
	
	
	Long  id ;
   String name ;
   String logo  ;
   boolean winner ;
   
   
     
   
public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getLogo() {
	return logo;
}

public void setLogo(String logo) {
	this.logo = logo;
}

public boolean isWinner() {
	return winner;
}

public void setWinner(boolean winner) {
	this.winner = winner;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

/**
 * 
 */
public Home() {
	super();
	// TODO Auto-generated constructor stub
}
   
} 
