package com.webhuong.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converter.TeamConverter;
import com.webhuong.project.entity.LeagueEntity;
import com.webhuong.project.entity.SeasonEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.entity.TeamSeasonEntity;
import com.webhuong.project.model.Teams;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.util.HttpUtil;

@Service
public class StatisticService {
	@Autowired
	private LeagueRepostitory leagueRepostitory;
	@Autowired
	private TeamConverter teamConverter;


	@Autowired
	private TeamRepository teamRepository;
	public void saveAll() {
		LeagueEntity league = leagueRepostitory.findById(39l).get();
//		for (SeasonEntity seasonEntity : league.getSeasons()) {
//
//			List<Teams> list = HttpUtil.getOject(
//					"https://v3.football.api-sports.io/teams?league="+league.getId() +"&"+" season=" + seasonEntity.getYear(), "response",
//					Teams.class);
//            TeamEntity    teamEntity = teamRepository.findById(33l).get();
//		//	for (Teams teams : list) {
//			
//				TeamSeasonEntity teamSeasonEntity = new TeamSeasonEntity();
//				
//
//				// teamEntity.getSeasons().add(seasonRepository.findById(integer).get());
//
//				teamRepository.save(teamEntity);
//
//			//}
//		}
		
		
		
	}
	
}
