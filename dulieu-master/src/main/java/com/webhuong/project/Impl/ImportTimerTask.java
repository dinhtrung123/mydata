package com.webhuong.project.Impl;

import java.util.TimerTask;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ImportTimerTask extends TimerTask {
	@Autowired
    private ImportService importService;
	
	@Override
	public void run() {
		

	 importService.fixtureFull();
//		
	}

	
}
