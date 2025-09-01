package com.webhuong.project.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

@Entity
@Table(name ="Venue")
public class VenueEntity extends BaseEntity  {
	
    	 @Id
    	
	    private Long id ;
  
	@Column(name = "name")
	private String  name ;
	
	@Column(name = "city")
	private String  city ;

	@OneToOne
	@JoinColumn(name = "team_id")
	private  TeamEntity teamEntity ;
	
//	@OneToMany(mappedBy = "venue")
//	private List<FixtureEntity2> fixtures = new ArrayList<>();
	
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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}



	
}
