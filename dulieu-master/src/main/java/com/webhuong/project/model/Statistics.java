package com.webhuong.project.model;

import java.util.ArrayList;
import java.util.List;

public class Statistics {
	Team team =new Team() ;
	List<Statistic> Statistics =  new ArrayList<Statistic>() ;
	League league = new League();
	Games games = new Games();
	String offsides ;
	Shots shots = new Shots();
	Goals goals = new Goals() ;
	Passes passes = new Passes();
	Tackles tackles = new Tackles() ;
	Substitutes substitutes = new Substitutes();
	Duels duels = new Duels() ;
	Dribbles dribbles = new Dribbles() ;
	
	Fouls fouls = new Fouls() ;
	Cards cards = new Cards() ;
	
	Penaltys penalty = new Penaltys() ;
	
	/**
	 * @param team
	 * @param statistics
	 */

	
	
	public Team getTeam() {
		return team;
	}
	
	public League getLeague() {
		return league;
	}

	public void setLeague(League league) {
		this.league = league;
	}

	public Games getGames() {
		return games;
	}

	public void setGames(Games games) {
		this.games = games;
	}

	public String getOffsides() {
		return offsides;
	}

	public void setOffsides(String offsides) {
		this.offsides = offsides;
	}

	public Shots getShots() {
		return shots;
	}

	public void setShots(Shots shots) {
		this.shots = shots;
	}

	public Goals getGoals() {
		return goals;
	}

	public void setGoals(Goals goals) {
		this.goals = goals;
	}

	public Passes getPasses() {
		return passes;
	}

	public void setPasses(Passes passes) {
		this.passes = passes;
	}

	public Tackles getTackles() {
		return tackles;
	}

	public void setTackles(Tackles tackles) {
		this.tackles = tackles;
	}

	public Substitutes getSubstitutes() {
		return substitutes;
	}

	public void setSubstitutes(Substitutes substitutes) {
		this.substitutes = substitutes;
	}

	public Duels getDuels() {
		return duels;
	}

	public void setDuels(Duels duels) {
		this.duels = duels;
	}

	public Dribbles getDribbles() {
		return dribbles;
	}

	public void setDribbles(Dribbles dribbles) {
		this.dribbles = dribbles;
	}

	public Fouls getFouls() {
		return fouls;
	}

	public void setFouls(Fouls fouls) {
		this.fouls = fouls;
	}

	public Cards getCards() {
		return cards;
	}

	public void setCards(Cards cards) {
		this.cards = cards;
	}

	public Penaltys getPenalty() {
		return penalty;
	}

	public void setPenalty(Penaltys penalty) {
		this.penalty = penalty;
	}

	public Statistics() {
		super();
		// TODO Auto-generated constructor stub
	}
	public void setTeam(Team team) {
		this.team = team;
	}
	public List<Statistic> getStatistics() {
		return Statistics;
	}
	public void setStatistics(List<Statistic> statistics) {
		Statistics = statistics;
	}
	
	
}
