package com.webhuong.project.entity;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Team")
public class TeamEntity extends BaseEntity {
	@Id

	private Long id;

	@Column(name = "name")
	private String name;

	@Column(name = "country")
	private String country;

	@Column(name = "founded")
	private Integer founded;

	@Column(name = "national")
	private Boolean national;

	@Column(name = "logo")
	private String logo;

	@Column(name = "code")
	private String code;
	
	   @OneToMany( mappedBy = "team", cascade = CascadeType.ALL)
	   	private List<GoalEntity> goal = new ArrayList<>();
	  
	@OneToMany(mappedBy = "team")
	private List<EventEntity> events = new ArrayList<>();

	@OneToMany(mappedBy = "team")
	private List<LineupEntity> lineups = new ArrayList<>();

	@OneToMany(mappedBy = "team")
	private List<StatisticEntity> statisticEntities = new ArrayList<>();

	@ManyToMany(mappedBy = "teams", cascade = CascadeType.ALL)
	private List<FixtureEntity> fixtures = new ArrayList<>();

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "league_team", joinColumns = @JoinColumn(name = "leagueid"), inverseJoinColumns = @JoinColumn(name = "teamid"))
	private List<LeagueEntity> leagues = new ArrayList<>();

	@ManyToMany(mappedBy = "teams", cascade = CascadeType.ALL)
	private List<PlayerEntity> players = new ArrayList<>();
	
	
	
	

	public List<GoalEntity> getGoal() {
		return goal;
	}

	public void setGoal(List<GoalEntity> goal) {
		this.goal = goal;
	}

	public List<PlayerEntity> getPlayers() {
		return players;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public void setPlayers(List<PlayerEntity> players) {
		this.players = players;
	}

	public List<FixtureEntity> getFixtures() {
		return fixtures;
	}

	public void setFixtures(List<FixtureEntity> fixtures) {
		this.fixtures = fixtures;
	}

	public List<EventEntity> getEvents() {
		return events;
	}

	public void setEvents(List<EventEntity> events) {
		this.events = events;
	}

	public List<LineupEntity> getLineups() {
		return lineups;
	}

	public void setLineups(List<LineupEntity> lineups) {
		this.lineups = lineups;
	}

	public List<LeagueEntity> getLeagues() {
		return leagues;
	}

	public void setLeagues(List<LeagueEntity> leagues) {
		this.leagues = leagues;
	}

	// @JsonBackReference
//	@ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
//	@JoinTable(name = "team_season", joinColumns = @JoinColumn(name = "teamid"), inverseJoinColumns = @JoinColumn(name = "seasonid"))
//	private List<SeasonEntity> seasons = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<StatisticEntity> getStatisticEntities() {
		return statisticEntities;
	}

	public void setStatisticEntities(List<StatisticEntity> statisticEntities) {
		this.statisticEntities = statisticEntities;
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

	public Integer getFounded() {
		return founded;
	}

	public void setFounded(Integer founded) {
		this.founded = founded;
	}

	public Boolean getNational() {
		return national;
	}

	public void setNational(Boolean national) {
		this.national = national;
	}

	public String getLogo() {
		return logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
	}

}
