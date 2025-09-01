package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Transfer")
public class TransferEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "date")
	private String date ;
	
	@Column(name = "type")
	private String type ;

	
	@Column(name = "update1")
    private String update1 ;
//    
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
	  private PlayerEntity player;
//	
	 @ManyToMany(fetch = FetchType.LAZY)
		@JoinTable(name = "transfer_teamtransfer", joinColumns = @JoinColumn(name = "transferid"), inverseJoinColumns = @JoinColumn(name = "teamtransferid"))
	   private List<TeamTransfer> teamtransfers = new ArrayList<>();
	 




	public List<TeamTransfer> getTeamtransfers() {
		return teamtransfers;
	}

	public void setTeamtransfers(List<TeamTransfer> teamtransfers) {
		this.teamtransfers = teamtransfers;
	}

	public String getUpdate1() {
		return update1;
	}

	public void setUpdate1(String update1) {
		this.update1 = update1;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public PlayerEntity getPlayer() {
		return player;
	}

	public void setPlayer(PlayerEntity player) {
		this.player = player;
	}


	
	
}
