package com.webhuong.project.converterDto;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.GoalEntity2;
import com.webhuong.project.entity.Statistic2Entity;
import com.webhuong.project.entity.TeamEntity2;
import com.webhuong.project.entity.ValueEntity;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.Statistic2Repository;

@Component
public class FixtureConverterDto {

	@Autowired
	private TeamConverterDto teamConverterDto;
	
	@Autowired
	private BetConverterDto betConverterDto;
	@Autowired
	private ValueConverterDto vConverterDto;
	
	
	@Autowired
	private Fixture2Repository fixtureRepository;

	@Autowired
	private Statistic2Repository statisticRepository;
	
	
	@Autowired
	private GoalsConverterDto goalsConverterDto;
	
	@Autowired
	private StatisticConverterDto statisticConverterDto;
	

	public FixtureDto toDto(FixtureEntity2 fixtureEntity ) {
		ModelMapper mapper = new ModelMapper();
		FixtureDto fixtureDto = mapper.map(fixtureEntity, FixtureDto.class);
		for (TeamEntity2 teamEntity : fixtureEntity.getTeams()) {
			fixtureDto.getTeamDtos().add(teamConverterDto.toDto(teamEntity));
		}
		for (ValueEntity value : fixtureEntity.getValues()  ) {
		 fixtureDto.getValueDtos().add(vConverterDto.toDto(value) ) ;
		 } 
		
		for (GoalEntity2 goalEntity2 : fixtureEntity.getGoals()) {
			fixtureDto.getGoalsDtos().add(goalsConverterDto.toDto(goalEntity2));
		}
//		
//		for (Statistic2Entity statistic2Entity : fixtureEntity.getStatistics() ) {
//			fixtureDto.getStatisticDtos().add(statisticConverterDto.toDto(statistic2Entity));
//		}
		
		


		return fixtureDto;
	}

}
