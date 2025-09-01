package com.webhuong.project.entity;




import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Basic;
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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.util.Date;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "Fixture2")

public class FixtureEntity2 extends BaseEntity{
	
	
	
	@Id
	@Basic(optional = false)
    @Column(name = "id",unique=true, nullable = false)
   	private Long id;
	

	@Column(name = "referee")
	private String referee;

	@Column(name = "timezone")
	private String timezone;

	@Column(name = "timestamp")
	private Long timestamp;
	
	
	@Column(name = "createddate")
	private OffsetDateTime createddate;
	
	

	@ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinTable(name = "fixture2_team2", joinColumns = @JoinColumn(name = "fixtureid"), inverseJoinColumns = @JoinColumn(name = "teamid"))
	private List<TeamEntity2> teams = new ArrayList<>();
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "league_id")	
	private LeagueEntity2 leagueEntity2;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "home_id")	
	private HomeEntity homeEntity;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "away_id")	
	private AwayEntity awayEntity;
	
	 @OneToMany( mappedBy = "fixture", cascade = CascadeType.ALL)
		private List<GoalEntity2> goals = new ArrayList<>();
	 
	 @OneToMany(mappedBy = "fixture", cascade = CascadeType.ALL, orphanRemoval = true)
		private List<Statistic2Entity> statistics = new ArrayList<>();
	 
	 @ManyToMany(fetch = FetchType.LAZY)
		@JoinTable(name = "fixture2_bet", joinColumns = @JoinColumn(name = "fixture2"), inverseJoinColumns = @JoinColumn(name = "bet"))
	
	 private List<Bet> bets = new ArrayList<>();
	 
	 
	 @OneToMany( mappedBy = "fixture", cascade = CascadeType.ALL)
		private List<ValueEntity> values = new ArrayList<>();
	
	 
	 



	




	public OffsetDateTime getCreateddate() {
		return createddate;
	}

	public void setCreateddate(OffsetDateTime createddate) {
		this.createddate = createddate;
	}

	public HomeEntity getHomeEntity() {
		return homeEntity;
	}

	public void setHomeEntity(HomeEntity homeEntity) {
		this.homeEntity = homeEntity;
	}

	public AwayEntity getAwayEntity() {
		return awayEntity;
	}

	public void setAwayEntity(AwayEntity awayEntity) {
		this.awayEntity = awayEntity;
	}

	public List<ValueEntity> getValues() {
		return values;
	}

	public void setValues(List<ValueEntity> values) {
		this.values = values;
	}

	public List<Bet> getBets() {
		return bets;
	}

	public void setBets(List<Bet> bets) {
		this.bets = bets;
	}

	public LeagueEntity2 getLeagueEntity2() {
		return leagueEntity2;
	}

	public void setLeagueEntity2(LeagueEntity2 leagueEntity2) {
		this.leagueEntity2 = leagueEntity2;
	}

	

	public List<Statistic2Entity> getStatistics() {
		return statistics;
	}

	public void setStatistics(List<Statistic2Entity> statistics) {
		this.statistics = statistics;
	}

	public List<GoalEntity2> getGoals() {
		return goals;
	}

	public void setGoals(List<GoalEntity2> goals) {
		this.goals = goals;
	}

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

	public Long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Long timestamp) {
		this.timestamp = timestamp;
	}
	
	
}
