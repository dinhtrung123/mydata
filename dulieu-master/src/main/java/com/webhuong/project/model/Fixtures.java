package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class Fixtures {
    Long  id ;
   Teams teams = new Teams() ;
    Fixture fixture = new Fixture(); 
    League league = new League() ;
    Goal goals = new Goal() ;
    Score score = new  Score() ;
    List<Lineup> lineups = new ArrayList<Lineup>(); 
    ArrayList<Event> events = new ArrayList<Event>() ;
    
   ArrayList<Statistics> statistics = new ArrayList<Statistics>() ;
   
   List<Players> players = new ArrayList<Players>() ;
   




public List<Players> getPlayers() {
	return players;
}

public void setPlayers(List<Players> players) {
	this.players = players;
}

public List<Lineup> getLineups() {
	return lineups;
}

public void setLineups(List<Lineup> lineups) {
	this.lineups = lineups;
}

public ArrayList<Event> getEvents() {
	return events;
}

public void setEvents(ArrayList<Event> events) {
	this.events = events;
}

public ArrayList<Statistics> getStatistics() {
	return statistics;
}

public void setStatistics(ArrayList<Statistics> statistics) {
	this.statistics = statistics;
}



public Score getScore() {
		return score;
	}

	public void setScore(Score score) {
		this.score = score;
	}





public Goal getGoals() {
		return goals;
	}

	public void setGoals(Goal goals) {
		this.goals = goals;
	}

public League getLeague() {
		return league;
	}

	public void setLeague(League league) {
		this.league = league;
	}

public Fixture getFixture() {
		return fixture;
	}

	public void setFixture(Fixture fixture) {
		this.fixture = fixture;
	}

public Teams getTeams() {
	return teams;
}

public void setTeams(Teams teams) {
	this.teams = teams;
}

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

/**
 * 
 */
public Fixtures() {
	super();
	// TODO Auto-generated constructor stub
}
   
}
