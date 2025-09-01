package com.webhuong.project.dto;

public class TeamDto {
	

	private Long id;

	
	private String name;

	
	private String country;

	
	private Integer founded;

	
	private Boolean national;

	
	private String logo;

	
	private String code;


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


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public Integer getFounded() {
		return founded;
	}


	public void setFounded(Integer founded) {
		this.founded = founded;
	}


	public Boolean getNational() {
		return national;
	}


	public void setNational(Boolean national) {
		this.national = national;
	}


	public String getLogo() {
		return logo;
	}


	public void setLogo(String logo) {
		this.logo = logo;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}
	
	
	
}
