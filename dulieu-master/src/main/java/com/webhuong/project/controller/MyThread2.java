package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.repository.Fixture2Repository;

public class MyThread2 extends Thread {
	@Autowired
	private Fixture2Repository fixture2Repository;
	@Autowired
	private Fixture2Converter fixture2Converter;

	@Override
	public void run() {
		
//		for (long i =fixture2Repository.findByIdTrongKhoang(2700000,2720000).getId() ; i <= 2720000; i++) {
//			System.out.println("thứ tự trận đấu " + i);
////			//fixtureConverterOne(ids.get(i)) ;
//			//fixture2Converter.fixtureConverterOne(i) ;
//		
//		}
	}

}
