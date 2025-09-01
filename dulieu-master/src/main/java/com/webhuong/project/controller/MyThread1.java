package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.repository.Fixture2Repository;

public class MyThread1 extends Thread {
	@Autowired
	private Fixture2Repository fixture2Repository;
 @Autowired
	private Fixture2Converter fixture2Converter;
	 @Override
	public void run() {
//		 for (long i =fixture2Repository.findByIdTrongKhoang(2680000,2700000).getId() ; i <= 2700000; i++) {
//				System.out.println("thứ tự trận đấu " + i);
////				//fixtureConverterOne(ids.get(i)) ;
//				//fixture2Converter.fixtureConverterOne(i) ;
//			
//			}
	}	

}
