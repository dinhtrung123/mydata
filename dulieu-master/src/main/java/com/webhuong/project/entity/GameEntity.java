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
@Table(name = "Game")
public class GameEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "minutes")
	private Integer minutes ;
	
	@Column(name = "number")
	private Integer number ;
	
	@Column(name = "position")
	private String position ;
	
	@Column(name = "rating")
	private String rating ;
	
	@Column(name = "captain")
	private Boolean captain ;
	
	@Column(name = "substitute")
	private Boolean substitute ;
	
	@Column(name = "offsides")
	private Integer offsides ;

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;
	
	
	

	public Integer getOffsides() {
		return offsides;
	}

	public void setOffsides(Integer offsides) {
		this.offsides = offsides;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getMinutes() {
		return minutes;
	}

	public void setMinutes(Integer minutes) {
		this.minutes = minutes;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public Boolean getCaptain() {
		return captain;
	}

	public void setCaptain(Boolean captain) {
		this.captain = captain;
	}

	public Boolean getSubstitute() {
		return substitute;
	}

	public void setSubstitute(Boolean substitute) {
		this.substitute = substitute;
	}

	public PlayerEntity getPlayer() {
		return player;
	}

	public void setPlayer(PlayerEntity player) {
		this.player = player;
	}
	
	
	
	
	
}
