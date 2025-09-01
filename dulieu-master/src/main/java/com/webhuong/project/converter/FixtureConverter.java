package com.webhuong.project.converter;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.GoalEntity;
import com.webhuong.project.entity.PeriodsEntity;
import com.webhuong.project.entity.StatisticEntity;
import com.webhuong.project.entity.StatusEntity;
import com.webhuong.project.entity.TeamEntity;
import com.webhuong.project.model.Fixtures;
import com.webhuong.project.model.Statistics;
import com.webhuong.project.repository.AssistRepository;
import com.webhuong.project.repository.CoachRepository;
import com.webhuong.project.repository.EventRepository;
import com.webhuong.project.repository.FixtureRepository;
import com.webhuong.project.repository.GoalRepository;
import com.webhuong.project.repository.LineupRepository;
import com.webhuong.project.repository.PeriodsRepository;
import com.webhuong.project.repository.PlayerRepository;
import com.webhuong.project.repository.StartXIRepository;
import com.webhuong.project.repository.StatisticRepository;
import com.webhuong.project.repository.StatusRepository;
import com.webhuong.project.repository.SubstituteRepository;
import com.webhuong.project.repository.TeamRepository;
import com.webhuong.project.repository.TimeRepository;
import com.webhuong.project.repository.VennuRepository;

@Component
public class FixtureConverter {

	@Autowired
	private PeriodsRepository periodsRepository;
	@Autowired
	private StatusRepository statusRepository;
	@Autowired
	private GoalRepository goalRepository;

	@Autowired
	private FixtureRepository fixtureRepository;
	@Autowired
	private TimeRepository timeRepository;
	@Autowired
	private AssistRepository assistRepository;
	@Autowired
	private EventRepository eventRepository;
	@Autowired
	private PlayerRepository playerRepository;
	@Autowired
	private TeamRepository teamRepository;
	@Autowired
	private StatisticRepository statisticRepository;
	@Autowired
	private LineupRepository lineupRepository;
	@Autowired
	private StartXIRepository startXIRepository;
	@Autowired
	private CoachRepository coachRepository;

	@Autowired
	private VennuRepository vennuRepository;

	@Autowired
	private SubstituteRepository substituteRepository;

	public FixtureEntity toEntity(Fixtures fixtures) {

		

		ModelMapper mapper = new ModelMapper();
		FixtureEntity fixtureEntity = mapper.map(fixtures.getFixture(), FixtureEntity.class);
		PeriodsEntity periodsEntity = mapper.map(fixtures.getFixture().getPeriods(), PeriodsEntity.class);

		Optional<PeriodsEntity> periodsEntity2 = periodsRepository.findByFirstAndSecond(periodsEntity.getFirst(),
				periodsEntity.getSecond());
		if (periodsEntity2.isPresent() == false) {
			periodsRepository.save(periodsEntity);
		}
		fixtureEntity.setPeriods(
				periodsRepository.findByFirstAndSecond(periodsEntity.getFirst(), periodsEntity.getSecond()).get());

//		VenueEntity venueEntity = mapper.map(fixtures.getFixture().getVenue(), VenueEntity.class);	
//		if(venueEntity.getId() !=null)
//		{
//			fixtureEntity.setVenue(venueEntity);
//		}
//		

		StatusEntity statusEntity = mapper.map(fixtures.getFixture().getStatus(), StatusEntity.class);
		Optional<StatusEntity> statusEntity2 = statusRepository.findByChieuDaiAndChieuRongAndElapsed(
				statusEntity.getChieuDai(), statusEntity.getChieuRong(), statusEntity.getElapsed());
		if (statusEntity2.isPresent() == false) {
			statusRepository.save(statusEntity);
		}
		fixtureEntity.setStatus(statusRepository.findByChieuDaiAndChieuRongAndElapsed(statusEntity.getChieuDai(),
				statusEntity.getChieuRong(), statusEntity.getElapsed()).get());
		TeamEntity home = mapper.map(fixtures.getTeams().getHome(), TeamEntity.class);
		fixtureEntity.getTeams().add(home);
		TeamEntity away = mapper.map(fixtures.getTeams().getAway(), TeamEntity.class);
		fixtureEntity.getTeams().add(away);
		GoalEntity goalEntity = mapper.map(fixtures.getGoals(), GoalEntity.class);
		goalEntity.setGoal_type("home");
		goalEntity.setTeam(home);
		goalEntity.setFixture(fixtureEntity);
		goalEntity.setGoal_time(fixtures.getGoals().getHome());
		goalEntity.setFull_time(fixtures.getScore().getFulltime().getHome());
		goalEntity.setGoal_haif(fixtures.getScore().getHalftime().getHome());
		List<TeamEntity> teamHome = new ArrayList<>();
		teamHome.add(teamRepository.findById(fixtures.getTeams().getHome().getId()).get());

		Optional<GoalEntity> goOptional = goalRepository.findByFixtureAndTeam(fixtureEntity,
				home);

		if (goOptional.isPresent() == false) {
			goalRepository.save(goalEntity);
		}
//		if (fixtures.getScore().getFulltime().getHome() != null
//				&& fixtures.getScore().getHalftime().getHome() != null) {
//		//	fixtureEntity.setGoal(goalRepository
//					.findByMatchAndAll(fixtures.getGoals().getHome(), "home",
//							fixtures.getScore().getFulltime().getHome(), fixtures.getScore().getHalftime().getHome())
//					.get());
//
//		}

		GoalEntity goalEntity1 = mapper.map(fixtures.getGoals(), GoalEntity.class);

		goalEntity1.setGoal_type("away");
		goalEntity1.setGoal_time(fixtures.getGoals().getAway());
		goalEntity1.setFull_time(fixtures.getScore().getFulltime().getAway());
		goalEntity1.setGoal_haif(fixtures.getScore().getHalftime().getAway());
		goalEntity1.setTeam(away);
		goalEntity1.setFixture(fixtureEntity);
		List<TeamEntity> teamaway = new ArrayList<>();
		teamaway.add(teamRepository.findById(fixtures.getTeams().getAway().getId()).get());
		Optional<GoalEntity> goOptional1 = goalRepository.findByFixtureAndTeam(fixtureEntity,
				away);
		if (goOptional1.isPresent() == false) {
			goalRepository.save(goalEntity1);
		}

		DateTimeFormatter format = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
		//fixtureEntity.setCreatedby(ZonedDateTime.parse(fixtures.getFixture().getDate()).toOffsetDateTime());

		/*
		 * for (Event event : fixtures.getEvents()) { EventEntity entity =
		 * mapper.map(event, EventEntity.class); TimeEnity timeEnity =
		 * mapper.map(event.getTime(), TimeEnity.class); Optional<TimeEnity> timeEnity2
		 * = timeRepository.findByElapsedAndExtra(timeEnity.getElapsed(),
		 * timeEnity.getExtra()); if (timeEnity2.isPresent() == false) {
		 * timeRepository.save(timeEnity); }
		 * entity.setTime(timeRepository.findByElapsedAndExtra(timeEnity.getElapsed(),
		 * timeEnity.getExtra()).get()); TeamEntity teamEntity =
		 * mapper.map(event.getTeam(), TeamEntity.class);
		 * 
		 * entity.setTeam(teamRepository.findById(teamEntity.getId()).get());
		 * PlayerEntity playerEntity = mapper.map(event.getPlayer(),
		 * PlayerEntity.class); Optional<PlayerEntity> pOptional1 =
		 * playerRepository.findById(playerEntity.getId()); if (pOptional1.isPresent()
		 * == false) { playerRepository.save(playerEntity); }
		 * 
		 * PlayerEntity playerEntity2 =
		 * playerRepository.findById(event.getPlayer().getId()).get();
		 * entity.getPlayers().add(playerEntity2); AssistEnity assistEnity =
		 * mapper.map(event.getAssist(), AssistEnity.class); Optional<AssistEnity>
		 * assistEnity2 = assistRepository.findByName(assistEnity.getName()); if
		 * (assistEnity2.isPresent() == false && assistEnity.getId() != null) {
		 * assistRepository.save(assistEnity); } if (assistEnity.getId() != null) {
		 * entity.setAssis(assistRepository.findByName(assistEnity.getName()).get()); }
		 * 
		 * Optional<EventEntity> evenOptional =
		 * eventRepository.findByCommentsAndDetailAndType(event.getComments(),
		 * event.getDetail(), event.getType()); if (evenOptional.isPresent() == false) {
		 * eventRepository.save(entity); }
		 * 
		 * }
		 */
		fixtureRepository.save(fixtureEntity);
      
		for (Statistics statistics : fixtures.getStatistics()) {
			TeamEntity teamEntity = mapper.map(statistics.getTeam(), TeamEntity.class);
			StatisticEntity statisticEntity = new StatisticEntity();
			statisticEntity.setFixture(fixtureEntity);
			statisticEntity.setTeam(teamRepository.findById(teamEntity.getId()).get());
			if (statistics.getStatistics().get(0).getValue() != null) {
				statisticEntity.setShotsOnGoal(Integer.parseInt(statistics.getStatistics().get(0).getValue()));
			}
			if (statistics.getStatistics().get(1).getValue() != null) {
				statisticEntity.setShotsOffGoal(Integer.parseInt(statistics.getStatistics().get(1).getValue()));
			}
			if (statistics.getStatistics().get(2).getValue() != null) {
				statisticEntity.setTotalShots(Integer.parseInt(statistics.getStatistics().get(2).getValue()));
			}
			if (statistics.getStatistics().get(3).getValue() != null) {
				statisticEntity.setBlockedShots(Integer.parseInt(statistics.getStatistics().get(3).getValue()));
			}
			if (statistics.getStatistics().get(4).getValue() != null) {
				statisticEntity.setShotsInsidebox(Integer.parseInt(statistics.getStatistics().get(4).getValue()));
			}
			if (statistics.getStatistics().get(5).getValue() != null) {
				statisticEntity.setShotsOutsidebox(Integer.parseInt(statistics.getStatistics().get(5).getValue()));
			}
			if (statistics.getStatistics().get(6).getValue() != null) {
				statisticEntity.setFouls(Integer.parseInt(statistics.getStatistics().get(6).getValue()));
			}
			if (statistics.getStatistics().get(7).getValue() != null) {
				statisticEntity.setCornerKicks(Integer.parseInt(statistics.getStatistics().get(7).getValue()));
			}
			if (statistics.getStatistics().get(8).getValue() != null) {
				statisticEntity.setOffsides(Integer.parseInt(statistics.getStatistics().get(8).getValue()));
			}
			if (statistics.getStatistics().get(9).getValue() != null) {
				statisticEntity.setBallPossession(statistics.getStatistics().get(9).getValue());
			}
			if (statistics.getStatistics().get(10).getValue() != null) {
				statisticEntity.setYellowCards(Integer.parseInt(statistics.getStatistics().get(10).getValue()));
			}
			if (statistics.getStatistics().get(11).getValue() != null) {
				statisticEntity.setRedCards(Integer.parseInt(statistics.getStatistics().get(11).getValue()));
			}
			if (statistics.getStatistics().get(12).getValue() != null) {
				statisticEntity.setGoalkeeperSaves(Integer.parseInt(statistics.getStatistics().get(12).getValue()));
			}
			if (statistics.getStatistics().get(13).getValue() != null) {
				statisticEntity.setTotalPasses(Integer.parseInt(statistics.getStatistics().get(13).getValue()));
			}
			if (statistics.getStatistics().get(14).getValue() != null) {
				statisticEntity.setPassesAccurate(Integer.parseInt(statistics.getStatistics().get(14).getValue()));
			}
			if (statistics.getStatistics().get(15).getValue() != null) {
				statisticEntity.setPasses(statistics.getStatistics().get(15).getValue());
			}

			statisticRepository.save(statisticEntity);

		}
            
		/*
		 * for (Lineup lineup : fixtures.getLineups()) {
		 * 
		 * LineupEntity lineupEntity = mapper.map(lineup, LineupEntity.class);
		 * lineupEntity.setTeam(teamRepository.findById(lineup.getTeam().getId()).get())
		 * ; lineupEntity.setFixture(fixtureEntity); Optional<LineupEntity> liOptional =
		 * lineupRepository.findByFormationAndFixtureAndTeam(
		 * lineupEntity.getFormation(), lineupEntity.getFixture(),
		 * lineupEntity.getTeam()); if (liOptional.isPresent() == false) {
		 * lineupRepository.save(lineupEntity); } CoachEntity coachEntity =
		 * mapper.map(lineup.getCoach(), CoachEntity.class);
		 * coachEntity.setTeamEntity(teamRepository.findById(lineup.getTeam().getId()).
		 * get()); coachRepository.save(coachEntity); for (StartXI startXI :
		 * lineup.getStartXI()) { StartXIEntity startXIEntity = new StartXIEntity();
		 * System.out.println("id còn thiếu" + startXI.getPlayer().getId()); // xoa chỗ
		 * này if (playerRepository.findById(startXI.getPlayer().getId()).isPresent() ==
		 * false) { playerRepository.save(mapper.map(startXI.getPlayer(),
		 * PlayerEntity.class)); }
		 * startXIEntity.setPlayer(playerRepository.findById(startXI.getPlayer().getId()
		 * ).get()); startXIEntity.setLineup(lineupEntity); Optional<StartXIEntity>
		 * sOptional = startXIRepository.findByLineupAndPlayer(
		 * lineupRepository.findByFormationAndFixtureAndTeam(lineupEntity.getFormation()
		 * , lineupEntity.getFixture(), lineupEntity.getTeam()).get(),
		 * playerRepository.findById(startXI.getPlayer().getId()).get()); if
		 * (sOptional.isPresent() == false) { startXIRepository.save(startXIEntity); }
		 * 
		 * } for (Substitute substitute : lineup.getSubstitutes()) { SubstituteEntity
		 * substituteEntity = new SubstituteEntity(); // xóa bỏ if
		 * (playerRepository.findById(substitute.getPlayer().getId()).isPresent() ==
		 * false) { playerRepository.save(mapper.map(substitute.getPlayer(),
		 * PlayerEntity.class)); }
		 * substituteEntity.setPlayer(playerRepository.findById(substitute.getPlayer().
		 * getId()).get()); substituteEntity.setLineup(lineupEntity);
		 * Optional<SubstituteEntity> sOptional =
		 * substituteRepository.findByLineupAndPlayer(
		 * lineupRepository.findByFormationAndFixtureAndTeam(lineupEntity.getFormation()
		 * , lineupEntity.getFixture(), lineupEntity.getTeam()).get(),
		 * playerRepository.findById(substituteEntity.getPlayer().getId()).get()); if
		 * (sOptional.isPresent() == false) {
		 * substituteRepository.save(substituteEntity); }
		 * 
		 * } }
		 */

		fixtureRepository.save(fixtureEntity);

		return fixtureEntity;
	}

}
