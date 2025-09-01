package com.webhuong.project.controller;

import java.util.TimerTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.Impl.ImDateFixtureService;
@Component
public class ImportDateTimerTask extends TimerTask {

	@Autowired
    private  ImDateFixtureService imDateFixtureService ;

	@Override
	public void run() {
	
		imDateFixtureService.fixtureDate();
	}
	
	
	
	
}
