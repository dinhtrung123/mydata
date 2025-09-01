package com.webhuong.project.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name ="Bet")
public class Bet {
  
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id ;
	  
	    @Column(name = "createddate")
	    @CreatedDate
	    private OffsetDateTime  createddate ;

	    @Column(name = "modifieddate")
	    @Temporal(TemporalType.TIMESTAMP)
	    private  Date modifieddate ;

	    @Column(name = "createdby")
	    @CreatedBy
	    private String createdby ;

	    @Column(name = "modifiedby")
	    @LastModifiedBy
	    private String modifiedby ;
	    @Column(name = "name")
	     private String  name ;
	    
	    @ManyToMany(mappedBy = "bets")
		private List<FixtureEntity2> fixtures = new ArrayList<>();
	   
	    @OneToMany( mappedBy = "bet", cascade = CascadeType.ALL)
		private List<ValueEntity> values = new ArrayList<>();
	
	  

	public List<ValueEntity> getValues() {
			return values;
	}

		public void setValues(List<ValueEntity> values) {
			this.values = values;
		}


	public Bet() {
		super();
	}

	public Bet(String name) {
		super();
		this.name = name;
	}

	
	
	
	
	

	
	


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

	
	
	
}
