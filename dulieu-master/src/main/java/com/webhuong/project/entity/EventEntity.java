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
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name ="Event")
public class EventEntity extends BaseEntity {
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
    
    @Column(name = "type")
	private String  type ;
    
    @Column(name = "detail")
   	private String  detail ;
    
    @Column(name = "comments")
   	private String  comments ;
    
    
    
    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "time_id")
	  private TimeEnity time;
    
    
    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "fixture_id")
	  private FixtureEntity fixture;
    
    
  
    
    @ManyToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
	@JoinTable(name = "event_player", joinColumns = @JoinColumn(name = "eventid"), inverseJoinColumns = @JoinColumn(name = "playerid"))
	private List<PlayerEntity> players = new ArrayList<>();                
	
    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "assis_id")
	  private AssistEnity assis;
    

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "team_id")
	  private TeamEntity team;
    
    
	public List<PlayerEntity> getPlayers() {
		return players;
	}

	public void setPlayers(List<PlayerEntity> players) {
		this.players = players;
	}

	public TeamEntity getTeam() {
		return team;
	}

	public void setTeam(TeamEntity team) {
		this.team = team;
	}

	public TimeEnity getTime() {
		return time;
	}

	public void setTime(TimeEnity time) {
		this.time = time;
	}

	public FixtureEntity getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity fixture) {
		this.fixture = fixture;
	}



	public AssistEnity getAssis() {
		return assis;
	}

	public void setAssis(AssistEnity assis) {
		this.assis = assis;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}
    
    
    
    
	
}
