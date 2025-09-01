package com.webhuong.project.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;

@Entity
@Table(name = "Assist")
public class AssistEnity {
	@Id
	private Long id;

	@Column(name = "createddate")
	@CreatedDate
	private OffsetDateTime createddate;

	@Column(name = "modifieddate")
	@Temporal(TemporalType.TIMESTAMP)
	private Date modifieddate;

	@Column(name = "createdby")
	@CreatedBy
	private String createdby;

	@Column(name = "modifiedby")
	@LastModifiedBy
	private String modifiedby;

	@Column(name = "name")
	private String name;

	@OneToMany(mappedBy = "assis" , cascade = CascadeType.ALL)
	private List<EventEntity> events = new ArrayList<>();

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

	public String getModifiedby() {
		return modifiedby;
	}

	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<EventEntity> getEvents() {
		return events;
	}

	public void setEvents(List<EventEntity> events) {
		this.events = events;
	}

}
