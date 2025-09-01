package com.webhuong.project.dto;

import com.webhuong.project.entity.Bet;

public class ValueDto {

	private Long id;

	private String value;

	private String odd;

	private BetDto bet;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public BetDto getBet() {
		return bet;
	}

	public void setBet(BetDto bet) {
		this.bet = bet;
	}


	
	
	
	
}
