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
@Table(name = "Goals")
public class GoalsEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "total")
	private Integer total ;
	
	@Column(name = "conceded")
	private Integer conceded ;
	
	@Column(name = "assists")
	private Integer assists ;
	
	@Column(name = "saves")
	private Integer saves ;
	
	
	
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



	public Integer getConceded() {
		return conceded;
	}



	public void setConceded(Integer conceded) {
		this.conceded = conceded;
	}



	public Integer getAssists() {
		return assists;
	}



	public void setAssists(Integer assists) {
		this.assists = assists;
	}



	public Integer getSaves() {
		return saves;
	}



	public void setSaves(Integer saves) {
		this.saves = saves;
	}



	public PlayerEntity getPlayer() {
		return player;
	}



	public void setPlayer(PlayerEntity player) {
		this.player = player;
	}
	  
	  
	  
	  
	  
	  
	  
}
