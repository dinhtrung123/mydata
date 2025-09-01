package com.webhuong.project.model;

public class Coverage {
	Fixture fixtures = new Fixture() ;
	
  String standings ;
  String players; 
  String top_scorers;
  String top_assists;
  String top_cards ;
  String injuries ;
  String predictions ;
  String odds ;
  
  
/**
 * 
 */
public Coverage() {
	super();
	// TODO Auto-generated constructor stub
}

public Fixture getFixtures() {
	return fixtures;
}

public void setFixtures(Fixture fixtures) {
	this.fixtures = fixtures;
}

public String getStandings() {
	return standings;
}
public void setStandings(String standings) {
	this.standings = standings;
}
public String getPlayers() {
	return players;
}
public void setPlayers(String players) {
	this.players = players;
}
public String getTop_scorers() {
	return top_scorers;
}
public void setTop_scorers(String top_scorers) {
	this.top_scorers = top_scorers;
}
public String getTop_assists() {
	return top_assists;
}
public void setTop_assists(String top_assists) {
	this.top_assists = top_assists;
}
public String getTop_cards() {
	return top_cards;
}
public void setTop_cards(String top_cards) {
	this.top_cards = top_cards;
}
public String getInjuries() {
	return injuries;
}
public void setInjuries(String injuries) {
	this.injuries = injuries;
}
public String getPredictions() {
	return predictions;
}
public void setPredictions(String predictions) {
	this.predictions = predictions;
}
public String getOdds() {
	return odds;
}
public void setOdds(String odds) {
	this.odds = odds;
}
  
  
  
  
}
