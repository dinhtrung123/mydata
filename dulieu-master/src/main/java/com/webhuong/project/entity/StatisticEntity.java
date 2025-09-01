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

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

@Entity
@Table(name = "statistic")
public class StatisticEntity extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "ShotsOnGoal")
	private Integer shotsOnGoal;
    
	@Column(name = "shotsOffGoal")
	private Integer shotsOffGoal;

	@Column(name = "totalShots")
	private Integer totalShots;

	@Column(name = "blockedShots")
	private Integer blockedShots;

	@Column(name = "shotsInsidebox")
	private Integer shotsInsidebox;

	@Column(name = "shotsOutsidebox")
	private Integer shotsOutsidebox;

	@Column(name = "fouls")
	private Integer fouls;

	@Column(name = "cornerKicks")
	private Integer cornerKicks;

	@Column(name = "offsides")
	private Integer offsides;

	@Column(name = "ballPossession")
	private String ballPossession;

	@Column(name = "yellowCards")
	private Integer yellowCards;

	@Column(name = "redCards")
	private Integer redCards;

	@Column(name = "goalkeeperSaves")
	private Integer goalkeeperSaves;

	@Column(name = "totalPasses")
	private Integer totalPasses;

	@Column(name = "passesAccurate")
	private Integer passesAccurate;

	@Column(name = "passes")
	private String passes;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "team_id")
	private TeamEntity team;

	@ManyToOne
	@Cascade(CascadeType.SAVE_UPDATE)
	@JoinColumn(name = "fixture_id")
	private FixtureEntity fixture;
	
	
	
	

	public Integer getShotsOnGoal() {
		return shotsOnGoal;
	}

	public void setShotsOnGoal(Integer shotsOnGoal) {
		this.shotsOnGoal = shotsOnGoal;
	}

	public Integer getShotsOffGoal() {
		return shotsOffGoal;
	}

	public void setShotsOffGoal(Integer shotsOffGoal) {
		this.shotsOffGoal = shotsOffGoal;
	}

	public Integer getTotalShots() {
		return totalShots;
	}

	public void setTotalShots(Integer totalShots) {
		this.totalShots = totalShots;
	}

	public Integer getBlockedShots() {
		return blockedShots;
	}

	public void setBlockedShots(Integer blockedShots) {
		this.blockedShots = blockedShots;
	}

	public Integer getShotsInsidebox() {
		return shotsInsidebox;
	}

	public void setShotsInsidebox(Integer shotsInsidebox) {
		this.shotsInsidebox = shotsInsidebox;
	}

	public Integer getShotsOutsidebox() {
		return shotsOutsidebox;
	}

	public void setShotsOutsidebox(Integer shotsOutsidebox) {
		this.shotsOutsidebox = shotsOutsidebox;
	}

	public Integer getFouls() {
		return fouls;
	}

	public void setFouls(Integer fouls) {
		this.fouls = fouls;
	}

	public Integer getCornerKicks() {
		return cornerKicks;
	}

	public void setCornerKicks(Integer cornerKicks) {
		this.cornerKicks = cornerKicks;
	}

	public Integer getOffsides() {
		return offsides;
	}

	public void setOffsides(Integer offsides) {
		this.offsides = offsides;
	}

     

	public String getBallPossession() {
		return ballPossession;
	}

	public void setBallPossession(String ballPossession) {
		this.ballPossession = ballPossession;
	}

	public Integer getYellowCards() {
		return yellowCards;
	}

	public void setYellowCards(Integer yellowCards) {
		this.yellowCards = yellowCards;
	}

	public Integer getRedCards() {
		return redCards;
	}

	public void setRedCards(Integer redCards) {
		this.redCards = redCards;
	}

	public Integer getGoalkeeperSaves() {
		return goalkeeperSaves;
	}

	public void setGoalkeeperSaves(Integer goalkeeperSaves) {
		this.goalkeeperSaves = goalkeeperSaves;
	}

	public Integer getTotalPasses() {
		return totalPasses;
	}

	public void setTotalPasses(Integer totalPasses) {
		this.totalPasses = totalPasses;
	}

	public Integer getPassesAccurate() {
		return passesAccurate;
	}

	public void setPassesAccurate(Integer passesAccurate) {
		this.passesAccurate = passesAccurate;
	}



	public String getPasses() {
		return passes;
	}

	public void setPasses(String passes) {
		this.passes = passes;
	}

	public FixtureEntity getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity fixture) {
		this.fixture = fixture;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public TeamEntity getTeam() {
		return team;
	}

	public void setTeam(TeamEntity team) {
		this.team = team;
	}

}
