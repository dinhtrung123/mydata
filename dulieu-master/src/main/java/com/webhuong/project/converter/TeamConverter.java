package com.webhuong.project.converter;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.model.Team;

@Component
public class TeamConverter {
	
	
	public TeamEntity toEntity(Team team){
		
		ModelMapper mapper = new ModelMapper();
		TeamEntity teamEntity = mapper.map(team, TeamEntity.class);
		
		
		return teamEntity;
		
	}
}
