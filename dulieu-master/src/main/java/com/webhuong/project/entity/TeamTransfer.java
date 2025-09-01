package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "teamtransfer")
public class TeamTransfer {
	@Id
	private Long id;

	@Column(name = "name")
	private String name;
	
	
	@Column(name = "logo")
	private String logo;
	
	
	@ManyToMany(mappedBy = "teamtransfers",cascade = CascadeType.ALL)
	private List<TransferEntity> transfers = new ArrayList<>();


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


	public String getLogo() {
		return logo;
	}


	public void setLogo(String logo) {
		this.logo = logo;
	}


	public List<TransferEntity> getTransfers() {
		return transfers;
	}


	public void setTransfers(List<TransferEntity> transfers) {
		this.transfers = transfers;
	}
	
	
	
	
}
