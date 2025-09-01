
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
@Table(name = "Fixture")
public class FixtureEntity extends BaseEntity {
	@Id
	private Long id;

	@Column(name = "referee")
	private String referee;

	@Column(name = "timezone")
	private String timezone;

	@Column(name = "timestamp")
	private Long timestamp;

	@ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinTable(name = "fixture_team", joinColumns = @JoinColumn(name = "fixtureid"), inverseJoinColumns = @JoinColumn(name = "teamid"))
	private List<TeamEntity> teams = new ArrayList<>();

//	    @ManyToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "venue_id" )
//	private  VenueEntity venue ;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "periods_id")
	private PeriodsEntity periods;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "status_id")
	private StatusEntity status;
	
	  @OneToMany( mappedBy = "fixture", cascade = CascadeType.ALL)
		private List<GoalEntity> goals = new ArrayList<>();
	  


	@OneToMany(mappedBy = "fixture", cascade = CascadeType.ALL)
	private List<EventEntity> events = new ArrayList<>();

	@OneToMany(mappedBy = "fixture", cascade = CascadeType.ALL)
	private List<LineupEntity> lineups = new ArrayList<>();

	@OneToMany(mappedBy = "fixture", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<StatisticEntity> statistics = new ArrayList<>();


	public List<StatisticEntity> getStatistics() {
		return statistics;
	}

	public void setStatistics(List<StatisticEntity> statistics) {
		this.statistics = statistics;
	}

	public List<TeamEntity> getTeams() {
		return teams;
	}

	public void setTeams(List<TeamEntity> teams) {
		this.teams = teams;
	}

//	public VenueEntity getVenue() {
//		return venue;
//	}
//
//	public void setVenue(VenueEntity venue) {
//		this.venue = venue;
//	}

	public List<LineupEntity> getLineups() {
		return lineups;
	}

	public void setLineups(List<LineupEntity> lineups) {
		this.lineups = lineups;
	}

	public List<EventEntity> getEvents() {
		return events;
	}

	public void setEvents(List<EventEntity> events) {
		this.events = events;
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

	public PeriodsEntity getPeriods() {
		return periods;
	}

	public void setPeriods(PeriodsEntity periods) {
		this.periods = periods;
	}

	public StatusEntity getStatus() {
		return status;
	}

	public void setStatus(StatusEntity status) {
		this.status = status;
	}


	


}
