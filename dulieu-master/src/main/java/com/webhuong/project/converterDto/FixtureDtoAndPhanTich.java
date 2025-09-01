package com.webhuong.project.converterDto;

import java.util.List;

import com.webhuong.project.dto.FixtureDto;

public class FixtureDtoAndPhanTich {

	private FixtureDto fixtureDto  ;
	
	private List<Object[]> thongKeHome ;
	
	private List<Object[]> thongKeAway ;
	
	
	
	



	public List<Object[]> getThongKeHome() {
		return thongKeHome;
	}

	public void setThongKeHome(List<Object[]> thongKeHome) {
		this.thongKeHome = thongKeHome;
	}

	public List<Object[]> getThongKeAway() {
		return thongKeAway;
	}

	public void setThongKeAway(List<Object[]> thongKeAway) {
		this.thongKeAway = thongKeAway;
	}

	public FixtureDto getFixtureDto() {
		return fixtureDto;
	}

	public void setFixtureDto(FixtureDto fixtureDto) {
		this.fixtureDto = fixtureDto;
	}


	
	
	
	
	
	
	
}
