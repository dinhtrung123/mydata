package com.webhuong.project.entity;

import java.time.OffsetDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name ="value")
public class ValueEntity extends BaseEntity  {
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
	
	@Column(name = "value")
	private String  value ;
	
	
	@Column(name = "odd")
	private String  odd ;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bet_id")

	  private Bet bet;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fixture_id")
	
	  private FixtureEntity2 fixture;
	
	


	public Bet getBet() {
		return bet;
	}

	public void setBet(Bet bet) {
		this.bet = bet;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public FixtureEntity2 getFixture() {
		return fixture;
	}

	public void setFixture(FixtureEntity2 fixture) {
		this.fixture = fixture;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getOdd() {
		return odd;
	}

	public void setOdd(String odd) {
		this.odd = odd;
	}

	
	
	
	
}
