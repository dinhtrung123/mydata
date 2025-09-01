package com.webhuong.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converter.FixtureConverter;
import com.webhuong.project.converter.TeamConverter;
import com.webhuong.project.converter.VennuConverter;
import com.webhuong.project.entity.LeagueEntity;
import com.webhuong.project.entity.SeasonEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.entity.VenueEntity;
import com.webhuong.project.model.Teams;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.repository.VennuRepository;
import com.webhuong.project.util.HttpUtil;

@Service
public class TeamService {
	@Autowired
	private LeagueRepostitory leagueRepostitory;
	@Autowired
	private TeamConverter teamConverter;
	
	@Autowired
	private TeamRepository teamRepository;
	
	@Autowired
	private VennuConverter VennuConverter ;
	
	
	@Autowired
	private VennuRepository vennuRepository ;
    @Autowired
    private FixtureConverter fixtureConverter;

	public void saveAllAndVenue() {
		//List<LeagueEntity> listLeague = leagueRepostitory.findAll();
	//	for (LeagueEntity league : listLeague) {
		LeagueEntity league = leagueRepostitory.findById(169l).get();
//			for (SeasonEntity seasonEntity : league.getSeasons()) {
//				List<Teams> list = HttpUtil.getOject(
//						"https://v3.football.api-sports.io/teams?league="+league.getId() +"&"+" season=" + seasonEntity.getYear(), "response",
//						Teams.class);	
//				TeamEntity teamEntity = new TeamEntity();
//				for (Teams teams : list) {
//					
//					 teamEntity = teamConverter.toEntity(teams.getTeam());				
//					teamEntity.getLeagues().add(league);
//					VenueEntity venueEntity = VennuConverter.toEntity(teams.getVenue()) ;
//				
//						Optional<VenueEntity> venueEntity2 = vennuRepository.findById(venueEntity.getId());
//						if (venueEntity2.isPresent() == false) {
//							vennuRepository.save(venueEntity);
//						}
//				
//				
//					teamRepository.save(teamEntity);
//					
//					
//					
//				}
//				
//			}
		
		}
	   }
//	}


