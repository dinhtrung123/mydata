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
@Table(name ="Cards")
public class CardsEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "yellow")
	private Integer yellow ;
	
	@Column(name = "red")
	private Integer red ;
	

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Integer getYellow() {
		return yellow;
	}


	public void setYellow(Integer yellow) {
		this.yellow = yellow;
	}


	public Integer getRed() {
		return red;
	}


	public void setRed(Integer red) {
		this.red = red;
	}


	public PlayerEntity getPlayer() {
		return player;
	}


	public void setPlayer(PlayerEntity player) {
		this.player = player;
	}

	
	
	
	
}
