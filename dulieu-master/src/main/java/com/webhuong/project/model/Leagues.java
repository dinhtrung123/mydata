package com.webhuong.project.model;

import java.util.ArrayList;

public class Leagues {
    League league = new League() ;
    Country country = new Country() ;
    ArrayList<Season> seasons = new ArrayList<>() ;
    Coverage coverage = new Coverage();
    
    


	public Coverage getCoverage() {
		return coverage;
	}

	public void setCoverage(Coverage coverage) {
		this.coverage = coverage;
	}

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}



	public ArrayList<Season> getSeasons() {
		return seasons;
	}

	public void setSeasons(ArrayList<Season> seasons) {
		this.seasons = seasons;
	}

	public League getLeague() {
		return league;
	}

	public void setLeague(League league) {
		this.league = league;
	}

	/**
	 * 
	 */
	public Leagues() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
