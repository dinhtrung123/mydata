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
@Table(name = "Duels")
public class DuelsEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "total")
	private Integer total ;
	
	@Column(name = "won")
	private Integer won ;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Integer getTotal() {
		return total;
	}


	public void setTotal(Integer total) {
		this.total = total;
	}


	public Integer getWon() {
		return won;
	}


	public void setWon(Integer won) {
		this.won = won;
	}


//	public PlayerEntity getPlayer() {
//		return player;
//	}
//
//
//	public void setPlayer(PlayerEntity player) {
//		this.player = player;
//	}
	
	
	
}
