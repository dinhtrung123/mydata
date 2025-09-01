package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.webhuong.project.Impl.ImportThreadService;
import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.repository.Fixture2Repository;
@Component
public class MyThread implements Runnable  {
	 @Autowired
		private Fixture2Repository fixture2Repository;
	 @Autowired
		private Fixture2Converter fixture2Converter;
	 
	 
	 
    @Override
    public void run() {
    	//for (long i =fixture2Repository.findByIdTrongKhoang(2680000,2700000).getId() ; i <= 2700000; i++) {
		//	System.out.println("thứ tự trận đấu " + i);
//			//fixtureConverterOne(ids.get(i)) ;
		//	fixture2Converter.fixtureConverterOne(2694661l) ;
		
		}
		
   // }
}
