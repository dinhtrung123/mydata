package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.Impl.ImDateFixtureService;
import com.webhuong.project.Impl.ImportService;
import com.webhuong.project.converter.Fixture2Converter;
@Component
public class ImportDateFixtureServiceImpl  implements ImDateFixtureService   {

	@Autowired
	private Fixture2Converter fixture2Converter;
	@Override
	public void fixtureDate() {
	
		//fixture2Converter.fixtureConverterDate("f=ft1");	
		
		fixture2Converter.fixtureConverterOne(2789138l);
		
		System.out.println("ket qua day roi ");
		
	}
 
}
