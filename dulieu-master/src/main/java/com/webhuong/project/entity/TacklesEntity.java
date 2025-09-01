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
@Table(name = "Tackles")
public class TacklesEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "total")
	private Integer total ;
	
	@Column(name = "blocks")
	private Integer blocks ;
	
	@Column(name = "interceptions")
	private Integer  interceptions ;
	

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;
	
	
}
