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
@Table(name ="periods")
public class PeriodsEntity extends BaseEntity {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id ;
	  
	
	
	@Column(name = "first")
	private Long  first ;
	
	@Column(name = "second")
	private Long  second ;
	
	
	@OneToMany( mappedBy = "periods", cascade = CascadeType.ALL)
	private List<FixtureEntity> news = new ArrayList<>();


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getFirst() {
		return first;
	}


	public void setFirst(Long first) {
		this.first = first;
	}


	public Long getSecond() {
		return second;
	}


	public void setSecond(Long second) {
		this.second = second;
	}


	public List<FixtureEntity> getNews() {
		return news;
	}


	public void setNews(List<FixtureEntity> news) {
		this.news = news;
	}
	
	
	
	
}
