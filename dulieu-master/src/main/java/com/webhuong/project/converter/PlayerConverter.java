package com.webhuong.project.converter;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.model.PlayerOne;
import com.webhuong.project.model.Team;
@Component
public class PlayerConverter {
public PlayerEntity toEntity(PlayerOne playerOne){
		
		ModelMapper mapper = new ModelMapper();
		PlayerEntity playerEntity = mapper.map(playerOne.getPlayer(), PlayerEntity.class);
	
		return playerEntity;
		
	}
}
