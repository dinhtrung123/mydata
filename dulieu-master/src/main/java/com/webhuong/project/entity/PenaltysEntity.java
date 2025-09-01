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
@Table(name = "Penaltys")
public class PenaltysEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "won")
	private Integer won ;
	
	@Column(name = "commited")
	private Integer commited ;
	

	@Column(name = "scored")
	private Integer scored ;
	
	

	@Column(name = "missed")
	private Integer missed ;
	
	@Column(name = "saved")
	private Integer saved ;
	
	@Column(name = "conceded")
	private Integer conceded ;
	

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;

	
	
	
	
	
	
}
