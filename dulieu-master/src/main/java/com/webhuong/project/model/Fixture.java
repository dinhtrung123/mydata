package com.webhuong.project.model;

public class Fixture {
  Long id ;
  String referee ;
  String timezone ;
  String date ;
  Long timestamp ;
  Periods periods = new Periods() ;
  Venue venue = new Venue() ;
  Status status = new Status() ;
  String hour ;
  boolean events ;
  
  boolean lineups ;
  boolean statistics_fixtures ;
  boolean statistics_players ;
  
  
  
  
public boolean isEvents() {
	return events;
}
public void setEvents(boolean events) {
	this.events = events;
}
public boolean isLineups() {
	return lineups;
}
public void setLineups(boolean lineups) {
	this.lineups = lineups;
}
public boolean isStatistics_fixtures() {
	return statistics_fixtures;
}
public void setStatistics_fixtures(boolean statistics_fixtures) {
	this.statistics_fixtures = statistics_fixtures;
}
public boolean isStatistics_players() {
	return statistics_players;
}
public void setStatistics_players(boolean statistics_players) {
	this.statistics_players = statistics_players;
}
public String getHour() {
	return hour;
}
public void setHour(String hour) {
	this.hour = hour;
}
public Status getStatus() {
	return status;
}
public void setStatus(Status status) {
	this.status = status;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getReferee() {
	return referee;
}
public void setReferee(String referee) {
	this.referee = referee;
}
public String getTimezone() {
	return timezone;
}
public void setTimezone(String timezone) {
	this.timezone = timezone;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public Long getTimestamp() {
	return timestamp;
}
public void setTimestamp(Long timestamp) {
	this.timestamp = timestamp;
}
public Periods getPeriods() {
	return periods;
}
public void setPeriods(Periods periods) {
	this.periods = periods;
}
public Venue getVenue() {
	return venue;
}
public void setVenue(Venue venue) {
	this.venue = venue;
}
/**
 * 
 */
public Fixture() {
	super();
	// TODO Auto-generated constructor stub
}
  
}
