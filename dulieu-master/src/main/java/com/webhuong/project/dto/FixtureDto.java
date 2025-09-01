package com.webhuong.project.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.webhuong.project.converter.StatisticDto;

public class FixtureDto {
	
	private Long id;

	
	private String referee;

	
	private String timezone;

	
	private Long timestamp;
	
	private List<BetDto> betDto = new ArrayList<>();
	private List<ValueDto> valueDtos = new ArrayList<>();
	private List<GoalsDto> goalsDtos = new ArrayList<>();
	
	private List<StatisticDto> statisticDtos = new ArrayList<>();
	
	
	List<TeamDto> teamDtos = new ArrayList<TeamDto>(); 
	 HashMap<String,Integer> hashMap1= new HashMap<String, Integer>();
	 
    HashMap<Long,Integer> hashMapBanThung = new HashMap<Long, Integer>();
    
	HashMap<Long,Integer> hashMapBanGhi = new HashMap<Long, Integer>() ; 
     
	HashMap<Long,Integer> hashMapGhiPhatGoc = new HashMap<Long, Integer>() ;
	
	HashMap<Long,Integer> hashMapBiPhatGoc = new HashMap<Long, Integer>() ;
	HashMap<Long,Integer> hashMapTheVang = new HashMap<Long, Integer>() ;
	
	HashMap<Long,Float> hashMapPhanTramGhiBan = new HashMap<Long, Float>() ;

	HashMap<Long,Float> hashMapPhanTramBanThung = new HashMap<Long, Float>() ;
	
	HashMap<Long,Float> hashMapPhanTramGhiGoc = new HashMap<Long, Float>() ;
	HashMap<Long,Float> hashMapPhanTramBiPhatGoc= new HashMap<Long, Float>() ;
	HashMap<Long,Float> hashMapPhanTramTheVang= new HashMap<Long, Float>() ;
  
	
	float phanTramGocDoiDau  ;
	
	float phanTramGhiBanDoiDau ;
	
	int tongSoTranDoiDau;
	
	float soTranGhiBan ;

	float soTranGhiGoc ;











	public List<StatisticDto> getStatisticDtos() {
		return statisticDtos;
	}




	public void setStatisticDtos(List<StatisticDto> statisticDtos) {
		this.statisticDtos = statisticDtos;
	}




	public List<GoalsDto> getGoalsDtos() {
		return goalsDtos;
	}




	public void setGoalsDtos(List<GoalsDto> goalsDtos) {
		this.goalsDtos = goalsDtos;
	}




	public float getSoTranGhiBan() {
		return soTranGhiBan;
	}




	public void setSoTranGhiBan(float soTranGhiBan) {
		this.soTranGhiBan = soTranGhiBan;
	}




	public float getSoTranGhiGoc() {
		return soTranGhiGoc;
	}




	public void setSoTranGhiGoc(float soTranGhiGoc) {
		this.soTranGhiGoc = soTranGhiGoc;
	}




	public float getPhanTramGocDoiDau() {
		return phanTramGocDoiDau;
	}




	public void setPhanTramGocDoiDau(float phanTramGocDoiDau) {
		this.phanTramGocDoiDau = phanTramGocDoiDau;
	}




	public float getPhanTramGhiBanDoiDau() {
		return phanTramGhiBanDoiDau;
	}




	public void setPhanTramGhiBanDoiDau(float phanTramGhiBanDoiDau) {
		this.phanTramGhiBanDoiDau = phanTramGhiBanDoiDau;
	}




	public int getTongSoTranDoiDau() {
		return tongSoTranDoiDau;
	}




	public void setTongSoTranDoiDau(int tongSoTranDoiDau) {
		this.tongSoTranDoiDau = tongSoTranDoiDau;
	}




	public HashMap<Long, Integer> getHashMapTheVang() {
		return hashMapTheVang;
	}




	public void setHashMapTheVang(HashMap<Long, Integer> hashMapTheVang) {
		this.hashMapTheVang = hashMapTheVang;
	}








	public HashMap<Long, Float> getHashMapPhanTramTheVang() {
		return hashMapPhanTramTheVang;
	}




	public void setHashMapPhanTramTheVang(HashMap<Long, Float> hashMapPhanTramTheVang) {
		this.hashMapPhanTramTheVang = hashMapPhanTramTheVang;
	}




	@JsonManagedReference
	public List<ValueDto> getValueDtos() {
		return valueDtos;
	}




	public void setValueDtos(List<ValueDto> valueDtos) {
		this.valueDtos = valueDtos;
	}


	


	public HashMap<Long, Integer> getHashMapBanThung() {
		return hashMapBanThung;
	}




	public void setHashMapBanThung(HashMap<Long, Integer> hashMapBanThung) {
		this.hashMapBanThung = hashMapBanThung;
	}




	public HashMap<Long, Integer> getHashMapBanGhi() {
		return hashMapBanGhi;
	}




	public void setHashMapBanGhi(HashMap<Long, Integer> hashMapBanGhi) {
		this.hashMapBanGhi = hashMapBanGhi;
	}




	public HashMap<Long, Integer> getHashMapGhiPhatGoc() {
		return hashMapGhiPhatGoc;
	}




	public void setHashMapGhiPhatGoc(HashMap<Long, Integer> hashMapGhiPhatGoc) {
		this.hashMapGhiPhatGoc = hashMapGhiPhatGoc;
	}




	public HashMap<Long, Integer> getHashMapBiPhatGoc() {
		return hashMapBiPhatGoc;
	}




	public void setHashMapBiPhatGoc(HashMap<Long, Integer> hashMapBiPhatGoc) {
		this.hashMapBiPhatGoc = hashMapBiPhatGoc;
	}




	public HashMap<Long, Float> getHashMapPhanTramGhiBan() {
		return hashMapPhanTramGhiBan;
	}




	public List<BetDto> getBetDto() {
		return betDto;
	}




	public void setBetDto(List<BetDto> betDto) {
		this.betDto = betDto;
	}




	public HashMap<Long, Float> getHashMapPhanTramGhiGoc() {
		return hashMapPhanTramGhiGoc;
	}




	public void setHashMapPhanTramGhiGoc(HashMap<Long, Float> hashMapPhanTramGhiGoc) {
		this.hashMapPhanTramGhiGoc = hashMapPhanTramGhiGoc;
	}




	public HashMap<Long, Float> getHashMapPhanTramBiPhatGoc() {
		return hashMapPhanTramBiPhatGoc;
	}




	public void setHashMapPhanTramBiPhatGoc(HashMap<Long, Float> hashMapPhanTramBiPhatGoc) {
		this.hashMapPhanTramBiPhatGoc = hashMapPhanTramBiPhatGoc;
	}




	public HashMap<Long, Float> getHashMapPhanTramBanThung() {
		return hashMapPhanTramBanThung;
	}




	public void setHashMapPhanTramBanThung(HashMap<Long, Float> hashMapPhanTramBanThung) {
		this.hashMapPhanTramBanThung = hashMapPhanTramBanThung;
	}



	public void setHashMapPhanTramGhiBan(HashMap<Long, Float> hashMapPhanTramGhiBan) {
		this.hashMapPhanTramGhiBan = hashMapPhanTramGhiBan;
	}




	public void setHashMap1(HashMap<String, Integer> hashMap1) {
		this.hashMap1 = hashMap1;
	}




	public HashMap<String, Integer> getHashMap1() {
		hashMap1.put("chuoi", 50) ;
		return hashMap1;
	}



	public List<TeamDto> getTeamDtos() {
		return teamDtos;
	}


	public void setTeamDtos(List<TeamDto> teamDtos) {
		this.teamDtos = teamDtos;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getReferee() {
		return referee;
	}


	public void setReferee(String referee) {
		this.referee = referee;
	}


	public String getTimezone() {
		return timezone;
	}


	public void setTimezone(String timezone) {
		this.timezone = timezone;
	}


	public Long getTimestamp() {
		return timestamp;
	}


	public void setTimestamp(Long timestamp) {
		this.timestamp = timestamp;
	}
	
	
	
	
}
