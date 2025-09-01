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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Goals2")
public class GoalEntity2 {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long goal_id ;
   
    @Column(name = "match_no")
    private Integer match_no ;
  	
    @Column(name = "goal_time")
    private Integer goal_time;
    
    @Column(name = "goal_type")
    private String goal_type ;
	
    @Column(name = "goal_haif")
    private Integer goal_haif	;
	
    @Column(name = "full_time")
    private Integer full_time	;
    
	
    @ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fixture_id")
	private FixtureEntity2 fixture;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id")
	private TeamEntity2 team;

	
	
	 @ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "home_id")
		private HomeEntity homeEntity;
	
	 @ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "away_id")
		private AwayEntity awayEntity;
	
	 
	 
	 

//	public TeamEntity2 getTeam2() {
//		return team2;
//	}
//
//	public void setTeam2(TeamEntity2 team2) {
//		this.team2 = team2;
//	}
//
//	public FixtureEntity2 getFixture2() {
//		return fixture2;
//	}
//
//	public void setFixture2(FixtureEntity2 fixture2) {
//		this.fixture2 = fixture2;
//	}


	public AwayEntity getAwayEntity() {
		return awayEntity;
	}

	public void setAwayEntity(AwayEntity awayEntity) {
		this.awayEntity = awayEntity;
	}

	public HomeEntity getHomeEntity() {
		return homeEntity;
	}

	public void setHomeEntity(HomeEntity homeEntity) {
		this.homeEntity = homeEntity;
	}

	public FixtureEntity2 getFixture() {
		return fixture;
	}


	public void setFixture(FixtureEntity2 fixture) {
		this.fixture = fixture;
	}

	public TeamEntity2 getTeam() {
		return team;
	}

	public void setTeam(TeamEntity2 team) {
		this.team = team;
	}

	public Long getGoal_id() {
		return goal_id;
	}

	public void setGoal_id(Long goal_id) {
		this.goal_id = goal_id;
	}

	public Integer getMatch_no() {
		return match_no;
	}

	public void setMatch_no(Integer match_no) {
		this.match_no = match_no;
	}

	public Integer getGoal_time() {
		return goal_time;
	}

	public void setGoal_time(Integer goal_time) {
		this.goal_time = goal_time;
	}

	public String getGoal_type() {
		return goal_type;
	}

	public void setGoal_type(String goal_type) {
		this.goal_type = goal_type;
	}

	public Integer getGoal_haif() {
		return goal_haif;
	}

	public void setGoal_haif(Integer goal_haif) {
		this.goal_haif = goal_haif;
	}

	public Integer getFull_time() {
		return full_time;
	}

	public void setFull_time(Integer full_time) {
		this.full_time = full_time;
	}

	
	
   

	
}
