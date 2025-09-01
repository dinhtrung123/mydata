package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.converter.StatisticDto;
import com.webhuong.project.entity.Statistic2Entity;

@Component
public class StatisticConverterDto {

	 public StatisticDto toDto (Statistic2Entity statistic2Entity){
		 ModelMapper mapper = new ModelMapper();
		 StatisticDto statisticDto = mapper.map(statistic2Entity, StatisticDto.class);
			
		 return statisticDto ;
	 }
	
	
	
}
