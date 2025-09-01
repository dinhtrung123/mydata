package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.dto.BetDto;
import com.webhuong.project.dto.ValueDto;
import com.webhuong.project.entity.ValueEntity;

@Component
public class ValueConverterDto {
 
	 public ValueDto toDto (ValueEntity valueEntity){
		 ModelMapper mapper = new ModelMapper();
		 ValueDto valueDto = mapper.map(valueEntity, ValueDto.class);
			
		 return valueDto ;
	 }
	
}
