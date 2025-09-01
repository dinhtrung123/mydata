package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.dto.GoalsDto;
import com.webhuong.project.dto.ValueDto;
import com.webhuong.project.entity.GoalEntity2;
import com.webhuong.project.entity.ValueEntity;
@Component
public class GoalsConverterDto {

	
	 public GoalsDto toDto (GoalEntity2 goalEntity2){
		 ModelMapper mapper = new ModelMapper();
		 GoalsDto goalsDto = mapper.map(goalEntity2, GoalsDto.class);
			
		 return goalsDto ;
	 }
	
}
