package com.webhuong.project.model;

public class Team {
  
	Long id ;
	String name ;
	String country ;
	String founded ;
	String national ;
	String logo ;	
	String update ;
	Colors colors = new Colors() ;
	String code ;
	

	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getUpdate() {
		return update;
	}
	public void setUpdate(String update) {
		this.update = update;
	}
	public Colors getColors() {
		return colors;
	}
	public void setColors(Colors colors) {
		this.colors = colors;
	}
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
	public String getFounded() {
		return founded;
	}
	public void setFounded(String founded) {
		this.founded = founded;
	}
	public String getNational() {
		return national;
	}
	public void setNational(String national) {
		this.national = national;
	}
	public String getLogo() {
		return logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}
	@Override
	public String toString() {
		return "team [id=" + id + ", name=" + name + ", country=" + country + ", founded=" + founded + ", national="
				+ national + ", logo=" + logo + "]";
	}
	/**
	 * 
	 */
	public Team() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
