package com.webhuong.project.analysis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.dto.TeamDto;
import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.TeamEntity;

public class FixtureNew {

	FixtureDto fixtureDto ;
	
	List<TeamDto> teamDtos = new ArrayList<>();
	
	
	HashMap<TeamDto,Integer> hashMapBanThung = new HashMap<TeamDto, Integer>();
    
	HashMap<TeamDto,Integer> hashMapBanGhi = new HashMap<TeamDto, Integer>() ; 
     
	HashMap<TeamDto,Float> hashMapGhiPhatGoc = new HashMap<TeamDto, Float>() ;
	
	HashMap<TeamDto,Float> hashMapBiPhatGoc = new HashMap<TeamDto, Float>() ;
	
	



	public List<TeamDto> getTeamDtos() {
		
		return teamDtos;
	}




	public void setTeamDtos(List<TeamDto> teamDtos) {
		this.teamDtos = teamDtos;
	}




	public FixtureDto getFixtureDto() {
		return fixtureDto;
	}




	public void setFixtureDto(FixtureDto fixtureDto) {
		this.fixtureDto = fixtureDto;
	}




	






	public HashMap<TeamDto, Integer> getHashMapBanThung() {
		return hashMapBanThung;
	}




	public void setHashMapBanThung(HashMap<TeamDto, Integer> hashMapBanThung) {
		this.hashMapBanThung = hashMapBanThung;
	}




	public HashMap<TeamDto, Integer> getHashMapBanGhi() {
		return hashMapBanGhi;
	}




	public void setHashMapBanGhi(HashMap<TeamDto, Integer> hashMapBanGhi) {
		this.hashMapBanGhi = hashMapBanGhi;
	}




	public HashMap<TeamDto, Float> getHashMapGhiPhatGoc() {
		return hashMapGhiPhatGoc;
	}




	public void setHashMapGhiPhatGoc(HashMap<TeamDto, Float> hashMapGhiPhatGoc) {
		this.hashMapGhiPhatGoc = hashMapGhiPhatGoc;
	}




	public HashMap<TeamDto, Float> getHashMapBiPhatGoc() {
		return hashMapBiPhatGoc;
	}




	public void setHashMapBiPhatGoc(HashMap<TeamDto, Float> hashMapBiPhatGoc) {
		this.hashMapBiPhatGoc = hashMapBiPhatGoc;
	}




	



	
	
	
	
	
}
