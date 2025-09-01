package com.webhuong.project.controller;

import java.util.TimerTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.converter.Fixture2Converter;
@Component
public class ImportWeekTimerTask extends TimerTask {
	@Autowired
	private Fixture2Converter fixture2Converter;
	@Override
	public void run() {
		fixture2Converter.fixtureConverterWeek();
		
	}

}
