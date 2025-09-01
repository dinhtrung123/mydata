package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "league2")
public class LeagueEntity2 {

	
	  @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "name")
	private String name;

	@Column(name = "type")
	private String type;

	@Column(name = "logo")
	private String logo;

	@Column(name = "round")
	private String round;
	
	@ManyToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
	@JoinTable(name = "league_season", joinColumns = @JoinColumn(name = "leagueid"), inverseJoinColumns = @JoinColumn(name = "seasonid"))
	private List<SeasonEntity> seasons = new ArrayList<>();   

	
	
	 public List<SeasonEntity> getSeasons() {
		return seasons;
	}

	public void setSeasons(List<SeasonEntity> seasons) {
		this.seasons = seasons;
	}

	public List<FixtureEntity2> getFixtureEntity2s() {
		return fixtureEntity2s;
	}

	public void setFixtureEntity2s(List<FixtureEntity2> fixtureEntity2s) {
		this.fixtureEntity2s = fixtureEntity2s;
	}

	@ManyToMany(mappedBy = "leagues",cascade = CascadeType.ALL)
	private List<TeamEntity2> teams = new ArrayList<>();
	

	 @OneToMany( mappedBy = "leagueEntity2", cascade = CascadeType.ALL)
		private List<FixtureEntity2> fixtureEntity2s = new ArrayList<>();
	 
	public List<TeamEntity2> getTeams() {
		return teams;
	}

	public void setTeams(List<TeamEntity2> teams) {
		this.teams = teams;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getLogo() {
		return logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
	}

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
	}
	
	
	
	
	
	
}
