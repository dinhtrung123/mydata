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
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "Lineup")
public class LineupEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "formation")
	private String formation;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fixture_id")
	private FixtureEntity fixture;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id")
	private TeamEntity team;

	@OneToMany(mappedBy = "lineup" , cascade=CascadeType.ALL)
	private List<StartXIEntity> startXIs = new ArrayList<>();

	
	
	public TeamEntity getTeam() {
		return team;
	}

	public void setTeam(TeamEntity team) {
		this.team = team;
	}

	public List<StartXIEntity> getStartXIs() {
		return startXIs;
	}

	public void setStartXIs(List<StartXIEntity> startXIs) {
		this.startXIs = startXIs;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFormation() {
		return formation;
	}

	public void setFormation(String formation) {
		this.formation = formation;
	}

	public FixtureEntity getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity fixture) {
		this.fixture = fixture;
	}

}
