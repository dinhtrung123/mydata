package com.webhuong.project.converter;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.entity.CountryEntity;
import com.webhuong.project.model.Country;

@Component
public class CountryConverter {
    
	public CountryEntity toEntity (Country country){
		ModelMapper mapper = new ModelMapper();
		CountryEntity countryEntity = mapper.map(country, CountryEntity.class);
		
		return countryEntity ;
	}
	
	
	
}
