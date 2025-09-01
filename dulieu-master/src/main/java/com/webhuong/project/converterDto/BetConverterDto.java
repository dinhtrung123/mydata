package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.dto.BetDto;
import com.webhuong.project.entity.Bet;
@Component
public class BetConverterDto {
	 public BetDto toDto (Bet bet){
		 ModelMapper mapper = new ModelMapper();
		 BetDto betDto = mapper.map(bet, BetDto.class);
			
		 return betDto ;
	 }
	
}
