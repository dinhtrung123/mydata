package com.webhuong.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converter.FixtureConverter;
import com.webhuong.project.converter.PlayerConverter;
import com.webhuong.project.converter.TeamConverter;
import com.webhuong.project.converter.VennuConverter;
import com.webhuong.project.entity.EventEntity;
import com.webhuong.project.entity.LeagueEntity;
import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.SeasonEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.entity.VenueEntity;
import com.webhuong.project.model.PlayerOne;
import com.webhuong.project.model.Teams;
import com.webhuong.project.repository.BirthRepository;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.repository.PlayerRepository;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.repository.VennuRepository;
import com.webhuong.project.util.HttpUtil;

@Service
public class PlayerService {
	@Autowired
	private LeagueRepostitory leagueRepostitory;
	@Autowired
	private TeamConverter teamConverter;

	@Autowired
	private TeamRepository teamRepository;

	@Autowired
	private VennuConverter VennuConverter;

	@Autowired
	private VennuRepository vennuRepository;
	@Autowired
	private FixtureConverter fixtureConverter;

	@Autowired
	private PlayerConverter playerConverter;

	@Autowired
	private BirthRepository birthRepository;

	@Autowired
	private PlayerRepository playerRepository;

	public void saveAllPlayer() {

		// List<LeagueEntity> listLeague = leagueRepostitory.findAll();
//		for (LeagueEntity league : listLeague) {
//		LeagueEntity league = leagueRepostitory.findById(169l).get();
//		for (SeasonEntity seasonEntity : league.getSeasons()) {
//			System.out.println(seasonEntity);
//			List<Teams> list = HttpUtil.getOject("https://v3.football.api-sports.io/teams?league=" + league.getId()
//					+ "&" + " season=" + seasonEntity.getYear(), "response", Teams.class);
//			TeamEntity teamEntity = new TeamEntity();
//			for (Teams teams : list) {
//
//				teamEntity = teamConverter.toEntity(teams.getTeam());
//				teamEntity.getLeagues().add(league);
//				VenueEntity venueEntity = VennuConverter.toEntity(teams.getVenue());
//				Optional<VenueEntity> venueEntity2 = vennuRepository.findById(venueEntity.getId());
//				if (venueEntity2.isPresent() == false) {
//					vennuRepository.save(venueEntity);
//				}
//				teamRepository.save(teamEntity);
//
//				
//				List<PlayerOne> listPlayer = HttpUtil
//						.getOject("https://v3.football.api-sports.io/players?league=169&season=" + seasonEntity.getYear()
//								+ "&team=" + teamEntity.getId(), "response", PlayerOne.class);
//				for (PlayerOne playerOne : listPlayer) {
//					PlayerEntity playerEntity = playerConverter.toEntity(playerOne);
//					playerEntity.getTeams().add(teamRepository.findById(teamEntity.getId()).get());
//					EventEntity e = new EventEntity();
//					e.setId(1l);
//					playerEntity.getEvents().add(e);
//					birthRepository.save(playerEntity.getBirth());
//					Optional<PlayerEntity> pOptional = playerRepository.findById(playerEntity.getId());
//					if(pOptional.isPresent()==false)
//					{
//						playerRepository.save(playerEntity);
//					}
//					
//				}
//
//			}

		}

	//}

}
