package com.webhuong.project.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "StartXI")
public class StartXIEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY , cascade=CascadeType.ALL )
	@JoinColumn(name = "lineup_id")
	
	private LineupEntity lineup;

	@ManyToOne(fetch = FetchType.LAZY )
	@JoinColumn(name = "player_id")
	private PlayerEntity player;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LineupEntity getLineup() {
		return lineup;
	}

	public void setLineup(LineupEntity lineup) {
		this.lineup = lineup;
	}

	public PlayerEntity getPlayer() {
		return player;
	}

	public void setPlayer(PlayerEntity player) {
		this.player = player;
	}

	

}
