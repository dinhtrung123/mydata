package com.webhuong.project.controller;
import java.util.Calendar;

import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.Impl.ImportWeekFixtureService;
import com.webhuong.project.converter.Fixture2Converter;


@Component
public class CustomTaskWeek extends TimerTask {

	
	@Autowired
	private ImportWeekTimerTask  importWeekTimerTask;
	
	
	public CustomTaskWeek() {
		
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	
	
	@PostConstruct
    @Transactional
	public void runTask() {
		
		Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
		System.out.println("error running thread " + calendar.getTime());
		//calendar.set(Calendar.DAY_OF_WEEK, Calendar.DAY_OF_MONTH);
//		calendar.set(Calendar.HOUR_OF_DAY, 00);
//		calendar.set(Calendar.MINUTE, 00);
//		calendar.set(Calendar.SECOND, 0);
//		calendar.set(Calendar.MILLISECOND, 0);

	

		Timer time = new Timer(); // Instantiate Timer Object
		long hours = 24;
		 
        // Convert given time (hours)in days
        long days = TimeUnit.DAYS.convert(hours, TimeUnit.HOURS);
 
        // Convert days in minutes
        long minutes = TimeUnit.MINUTES.convert(days, TimeUnit.DAYS);
        long giay = TimeUnit.MINUTES.toSeconds(minutes);
		//time.schedule(importWeekTimerTask,calendar.getTime() ,TimeUnit.SECONDS.toMillis(giay));
		
		// Start running the task on Monday at 15:40:00, period is set to 8 hours
		// if you want to run the task immediately, set the 2nd parameter to 0
		//time.schedule(new CustomTask(), calendar.getTime(), TimeUnit.SECONDS.toHours(24));
		//time.schedule(new CustomTask(), calendar.getTime(),  TimeUnit.SECONDS.toMillis(5));
	}
	

}
