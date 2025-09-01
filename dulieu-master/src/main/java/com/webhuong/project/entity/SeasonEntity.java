package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name ="Season")
public class SeasonEntity extends BaseEntity {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id ;
	   
		@Column(name = "year")
		private Integer  year ;
		
		@Column(name = "start")
		private String  start ;
		
		@Column(name = "end")
		private String  end ;
		
		@Column(name = "current")
		private Boolean  current ;
          
		  @ManyToMany(mappedBy = "seasons",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
		   private List<LeagueEntity2> leagues = new ArrayList<>();
   

		
		public List<LeagueEntity2> getLeagues() {
			return leagues;
		}

		public void setLeagues(List<LeagueEntity2> leagues) {
			this.leagues = leagues;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getStart() {
			return start;
		}

		public String getEnd() {
			return end;
		}

		public void setEnd(String end) {
			this.end = end;
		}

		public void setStart(String start) {
			this.start = start;
		}

		
		public Long getId() {
			return id;
		}
	
		public Integer getYear() {
			return year;
		}

		public void setYear(Integer year) {
			this.year = year;
		}

	

		public Boolean getCurrent() {
			return current;
		}

		public void setCurrent(Boolean current) {
			this.current = current;
		}
		
		
}
