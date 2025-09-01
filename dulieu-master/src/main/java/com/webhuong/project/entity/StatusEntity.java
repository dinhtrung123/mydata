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

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name ="Status")
public class StatusEntity extends BaseEntity  {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id ;


	@Column(name = "chieudai")
	private String  chieuDai ;
	
	@Column(name = "chieurong")
	private String  chieuRong ;
	
	
	@Column(name = "elapsed")
	private Integer  elapsed ;
	
	
	@OneToMany( mappedBy = "status", cascade = CascadeType.ALL)
	private List<FixtureEntity> news = new ArrayList<>();

	
	

	

	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	

	public String getChieuDai() {
		return chieuDai;
	}


	public void setChieuDai(String chieuDai) {
		this.chieuDai = chieuDai;
	}


	public String getChieuRong() {
		return chieuRong;
	}


	public void setChieuRong(String chieuRong) {
		this.chieuRong = chieuRong;
	}


	public Integer getElapsed() {
		return elapsed;
	}


	public void setElapsed(Integer elapsed) {
		this.elapsed = elapsed;
	}


	public List<FixtureEntity> getNews() {
		return news;
	}


	public void setNews(List<FixtureEntity> news) {
		this.news = news;
	}
	

	
	
	
	
}
