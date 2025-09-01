package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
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
@Table(name = "Away")
public class AwayEntity {


	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
	  private TeamEntity2 team;

	@OneToMany( mappedBy = "awayEntity", cascade = CascadeType.ALL)
	private List<FixtureEntity2> fixtureEntity2s = new ArrayList<>();
	
	
	@OneToMany( mappedBy = "awayEntity", cascade = CascadeType.ALL)
	private List<GoalEntity2> goalEntity2s = new ArrayList<>();
	

	public List<FixtureEntity2> getFixtureEntity2s() {
		return fixtureEntity2s;
	}

	public void setFixtureEntity2s(List<FixtureEntity2> fixtureEntity2s) {
		this.fixtureEntity2s = fixtureEntity2s;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TeamEntity2 getTeam() {
		return team;
	}

	public void setTeam(TeamEntity2 team) {
		this.team = team;
	}

	
}
