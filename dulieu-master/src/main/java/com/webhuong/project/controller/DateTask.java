package com.webhuong.project.controller;

import java.util.Date;
import java.util.TimerTask;

public class DateTask extends TimerTask  {
 
	 @Override
	    public void run() {
	        System.out.println("Current Time ：" + new Date());
	    }
	
	
}
