package com.webhuong.project.dto;

import java.time.OffsetDateTime;
import java.util.Date;

public class BetDto {

	private Long id;

	private OffsetDateTime createddate;

	private Date modifieddate;

	private String createdby;

	private String name;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public OffsetDateTime getCreateddate() {
		return createddate;
	}

	public void setCreateddate(OffsetDateTime createddate) {
		this.createddate = createddate;
	}

	public Date getModifieddate() {
		return modifieddate;
	}

	public void setModifieddate(Date modifieddate) {
		this.modifieddate = modifieddate;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	
	
	
	
}
