package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.dto.TeamDto;
import com.webhuong.project.entity.TeamEntity2;

@Component
public class TeamConverterDto {
   
	 public TeamDto toDto (TeamEntity2 teamEntity){
		 ModelMapper mapper = new ModelMapper();
		 TeamDto teamDto = mapper.map(teamEntity, TeamDto.class);
			
		 return teamDto ;
	 }
	
	
	
}
