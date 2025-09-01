package com.webhuong.project.controller;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import java.util.Date;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

public class TimerDemo {
//	public static void main(String[] args) {
//
//	
////		System.out.println("fahsfhsahfsdhf  fđ12121212121212121212");
////    TimerDemo timerDemo = new TimerDemo();
////    timerDemo.testScheduleDelayAndPeriod();
//	}

	void testScheduleDelayAndPeriod() {
		Timer timer = new Timer();
		System.out.println("Period： 2 seconds");
		System.out.println("In testScheduleDelayAndPeriod：" + new Date());

		timer.schedule(new DateTask(), 0, 5000);
	}

	

}
