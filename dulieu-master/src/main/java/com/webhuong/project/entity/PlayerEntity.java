package com.webhuong.project.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;

@Entity
@Table(name = "Player")
public class PlayerEntity extends BaseEntity {

	@Id
	private Long id;

	@Column(name = "name")
	private String name;

	@Column(name = "firstname")
	private String firstname;

	@Column(name = "lastname")
	private String lastname;

	@Column(name = "age")
	private Integer age;

	@Column(name = "nationality")
	private String nationality;

	@Column(name = "height")
	private String height;

	@Column(name = "injured")
	private String injured;

	@Column(name = "photo")
	private String photo;

	
	 
	 @ManyToMany(fetch = FetchType.LAZY)
		@JoinTable(name = "player_team", joinColumns = @JoinColumn(name = "playerid"), inverseJoinColumns = @JoinColumn(name = "teamid"))
	   private List<TeamEntity> teams = new ArrayList<>();

	 
	  @OneToMany(mappedBy = "player")
	   private List<TransferEntity> transfers = new ArrayList<>();
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "birth_id")
	private BirthEntity birth;
	
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<StartXIEntity> startXI = new ArrayList<>();
	
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<GameEntity> game = new ArrayList<>();
	  
//	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
//	   private List<ShotsEntity> shots = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<GoalsEntity> goals = new ArrayList<>();
	  
	  
//	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
//	   private List<PassesEntity> passes = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<TacklesEntity> tackles = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player")
	   private List<DuelsEntity> duels = new ArrayList<>();
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<DribblesEntity> dribbles = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<FoulsEntity> fouls = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<CardsEntity> cards = new ArrayList<>();
	  
	  
	  @OneToMany(mappedBy = "player",cascade = CascadeType.ALL)
	   private List<PenaltysEntity> penaltys = new ArrayList<>();
	  
	  @ManyToMany(mappedBy = "players",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
	   private List<EventEntity> events = new ArrayList<>();

//	
//	public List<TransferEntity> getTransfers() {
//		return transfers;
//	}
//
//	public void setTransfers(List<TransferEntity> transfers) {
//		this.transfers = transfers;
//	}

	public List<TeamEntity> getTeams() {
		return teams;
	}

	public void setTeams(List<TeamEntity> teams) {
		this.teams = teams;
	}

//	public List<PassesEntity> getPasses() {
//		return passes;
//	}
//
//	public void setPasses(List<PassesEntity> passes) {
//		this.passes = passes;
//	}

	public List<TacklesEntity> getTackles() {
		return tackles;
	}

	public void setTackles(List<TacklesEntity> tackles) {
		this.tackles = tackles;
	}

	public List<DuelsEntity> getDuels() {
		return duels;
	}

	public void setDuels(List<DuelsEntity> duels) {
		this.duels = duels;
	}

	public List<DribblesEntity> getDribbles() {
		return dribbles;
	}

	public void setDribbles(List<DribblesEntity> dribbles) {
		this.dribbles = dribbles;
	}

	public List<FoulsEntity> getFouls() {
		return fouls;
	}

	public void setFouls(List<FoulsEntity> fouls) {
		this.fouls = fouls;
	}

	public List<CardsEntity> getCards() {
		return cards;
	}

	public void setCards(List<CardsEntity> cards) {
		this.cards = cards;
	}

	public List<PenaltysEntity> getPenaltys() {
		return penaltys;
	}

	public void setPenaltys(List<PenaltysEntity> penaltys) {
		this.penaltys = penaltys;
	}


	public List<GoalsEntity> getGoals() {
		return goals;
	}

	public void setGoals(List<GoalsEntity> goals) {
		this.goals = goals;
	}

	public List<StartXIEntity> getStartXI() {
		return startXI;
	}

	public void setStartXI(List<StartXIEntity> startXI) {
		this.startXI = startXI;
	}

	public List<GameEntity> getGame() {
		return game;
	}

	public void setGame(List<GameEntity> game) {
		this.game = game;
	}

//	public List<ShotsEntity> getShots() {
//		return shots;
//	}
//
//	public void setShots(List<ShotsEntity> shots) {
//		this.shots = shots;
//	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getInjured() {
		return injured;
	}

	public void setInjured(String injured) {
		this.injured = injured;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public List<EventEntity> getEvents() {
		return events;
	}

	public void setEvents(List<EventEntity> events) {
		this.events = events;
	}

	
	public BirthEntity getBirth() {
		return birth;
	}

	public void setBirth(BirthEntity birth) {
		this.birth = birth;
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

}
