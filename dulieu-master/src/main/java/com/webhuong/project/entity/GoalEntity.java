package com.webhuong.project.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name ="Goal")
public class GoalEntity extends BaseEntity   {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long goal_id ;
   
    @Column(name = "match_no")
    private Integer match_no ;
  	
    @Column(name = "goal_time")
    private Integer goal_time;
    
    @Column(name = "goal_type")
    private String goal_type ;
    
//    @Column(name = "play_stage")
//    private Integer play_stage ;
    
//    @Column(name = "goal_schedule")
//    private String goal_schedule ;

    @Column(name = "goal_haif")
    private Integer goal_haif	;
	
    @Column(name = "full_time")
    private Integer full_time	;
    
//    @Column(name = "extratime")
//    private Integer extratime	;
    
//    @Column(name = "penalty")
//    private Integer penalty	;	
    

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fixture_id")
	private FixtureEntity fixture;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id")
	private TeamEntity team;
  
  
	public FixtureEntity getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity fixture) {
		this.fixture = fixture;
	}

	public TeamEntity getTeam() {
		return team;
	}

	public void setTeam(TeamEntity team) {
		this.team = team;
	}

	public Integer getFull_time() {
		return full_time;
	}

	public void setFull_time(Integer full_time) {
		this.full_time = full_time;
	}

	public Integer getGoal_haif() {
		return goal_haif;
	}

	public void setGoal_haif(Integer goal_haif) {
		this.goal_haif = goal_haif;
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

	
}
