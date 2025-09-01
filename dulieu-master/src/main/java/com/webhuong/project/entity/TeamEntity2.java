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
@Table(name = "Team2")
public class TeamEntity2 {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
	
	
	@ManyToMany(mappedBy = "bets", cascade = CascadeType.ALL)
	private List<FixtureEntity2> fixtures = new ArrayList<>();

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "league2_team2", joinColumns = @JoinColumn(name = "teamid"), inverseJoinColumns = @JoinColumn(name = "leagueid"))
	private List<LeagueEntity2> leagues = new ArrayList<>();
//	
	 @OneToMany( mappedBy = "team", cascade = CascadeType.ALL)
	   	private List<GoalEntity2> goal = new ArrayList<>();
	  
	 
	 
	 
	 @OneToMany(mappedBy = "team")
		private List<Statistic2Entity> statisticEntities = new ArrayList<>();
	
	 
	 @OneToMany(mappedBy = "team")
		private List<HomeEntity> homeEntities = new ArrayList<>();
	
	 
	 @OneToMany(mappedBy = "team")
		private List<AwayEntity> awayEntities = new ArrayList<>();
	
	 

	public List<HomeEntity> getHomeEntities() {
		return homeEntities;
	}

	public void setHomeEntities(List<HomeEntity> homeEntities) {
		this.homeEntities = homeEntities;
	}

	public List<FixtureEntity2> getFixtures() {
		return fixtures;
	}

	public void setFixtures(List<FixtureEntity2> fixtures) {
		this.fixtures = fixtures;
	}

	public List<Statistic2Entity> getStatisticEntities() {
		return statisticEntities;
	}

	public void setStatisticEntities(List<Statistic2Entity> statisticEntities) {
		this.statisticEntities = statisticEntities;
	}

	public List<GoalEntity2> getGoal() {
		return goal;
	}

	public void setGoal(List<GoalEntity2> goal) {
		this.goal = goal;
	}

	public List<LeagueEntity2> getLeagues() {
		return leagues;
	}

	public void setLeagues(List<LeagueEntity2> leagues) {
		this.leagues = leagues;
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

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}
	
	
	
	
}
