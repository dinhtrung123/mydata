package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.Statistic2Entity;
import com.webhuong.project.entity.TeamEntity2;

@Repository
public interface Statistic2Repository extends JpaRepository<Statistic2Entity,Long>  {
  
	Optional<Statistic2Entity> findByFixtureAndTeam(FixtureEntity2 fixtureEntity2 , TeamEntity2 teamEntity2 );
	
	 @Query(value ="select\r\n"
	 		+ "	case\r\n"
	 		+ "		when (a.team_id = ?1 ) then sum(a.corner_kicks)\r\n"
	 		+ "	end as ghiphatgoc\r\n"
	 		+ "from\r\n"
	 		+ "	(\r\n"
	 		+ "	select\r\n"
	 		+ "		*\r\n"
	 		+ "	from\r\n"
	 		+ "		(\r\n"
	 		+ "		select\r\n"
	 		+ "			f.id ,\r\n"
	 		+ "			f.createddate ,\r\n"
	 		+ "			s.team_id ,\r\n"
	 		+ "			s.corner_kicks\r\n"
	 		+ "		from\r\n"
	 		+ "			bongda.fixture2 f\r\n"
	 		+ "		inner join bongda.statistic2 s on\r\n"
	 		+ "			s.fixture_id = f.id\r\n"
	 		+ "		inner join bongda.fixture2_team2 ft on\r\n"
	 		+ "			ft.fixtureid = f.id\r\n"
	 		+ "		where\r\n"
	 		+ "			ft.teamid = ?1\r\n"
	 		+ "			and cast(f.createddate as DATE) < ?2 \r\n"
	 		+ "  ) as a\r\n"
	 		+ "	where\r\n"
	 		+ "		a.team_id = ?1\r\n"
	 		+ "	order by\r\n"
	 		+ "		a.createddate desc\r\n"
	 		+ "	limit ?3) as a\r\n"
	 		+ "group by\r\n"
	 		+ "	a.team_id = ?1",nativeQuery = true)
		Integer getTongghiPhatGoc(Long teamId ,String date , int limitTran ); 
		
		 
		 @Query(value =" select\r\n"
		 		+ "	case\r\n"
		 		+ "	when (a.team_id != ?1) then  SUM(a.corner_kicks)\r\n"
		 		+ "end as biphatgoc\r\n"
		 		+ "from\r\n"
		 		+ "	(\r\n"
		 		+ "select\r\n"
		 		+ "*\r\n"
		 		+ "from\r\n"
		 		+ "(\r\n"
		 		+ "select\r\n"
		 		+ "		f.id ,\r\n"
		 		+ "	f.createddate ,\r\n"
		 		+ "		s.team_id ,\r\n"
		 		+ "		s.corner_kicks\r\n"
		 		+ "from\r\n"
		 		+ "		bongda.fixture2 f\r\n"
		 		+ "left join bongda.statistic2 s on\r\n"
		 		+ "		s.fixture_id = f.id\r\n"
		 		+ "left join bongda.fixture2_team2 ft on\r\n"
		 		+ "		ft.fixtureid = f.id\r\n"
		 		+ "where\r\n"
		 		+ "		ft.teamid = ?1\r\n"
		 		+ "	and cast(f.createddate as DATE) < ?2\r\n"
		 		+ "	) as a\r\n"
		 		+ "where\r\n"
		 		+ "a.team_id != ?1\r\n"
		 		+ "order by\r\n"
		 		+ "		a.createddate desc\r\n"
		 		+ "limit ?3 ) as a\r\n"
		 		+ "group by\r\n"
		 		+ "	a.team_id = ?1 ",nativeQuery = true)
		 Integer getTongBiPhatGoc(Long teamId ,String date , int limitTran); 
		 
		 
		 
		 @Query(value ="select\r\n"
		 		+ "  case\r\n"
		 		+ "      when (a.team_id = ?1 ) then sum(a.the_vang)\r\n"
		 		+ "end as tongBanThungLuoi\r\n"
		 		+ "from\r\n"
		 		+ "  (\r\n"
		 		+ "select\r\n"
		 		+ "*\r\n"
		 		+ "from\r\n"
		 		+ "(\r\n"
		 		+ "select\r\n"
		 		+ "	f.id ,\r\n"
		 		+ "	f.createddate ,\r\n"
		 		+ "	s.team_id ,\r\n"
		 		+ "	s.the_vang\r\n"
		 		+ "from\r\n"
		 		+ "	bongda.fixture2 f\r\n"
		 		+ "inner join bongda.statistic2 s   on\r\n"
		 		+ "	s.fixture_id = f.id\r\n"
		 		+ "inner join bongda.fixture2_team2 ft on\r\n"
		 		+ "	ft.fixtureid = f.id\r\n"
		 		+ "where\r\n"
		 		+ "	ft.teamid = ?1\r\n"
		 		+ "	and cast(f.createddate as DATE) <  ?2\r\n"
		 		+ " ) as a\r\n"
		 		+ "where\r\n"
		 		+ "a.team_id = ?1\r\n"
		 		+ "order by\r\n"
		 		+ "    a.createddate desc\r\n"
		 		+ "limit ?3) as a\r\n"
		 		+ "group by\r\n"
		 		+ "  a.team_id =?1",nativeQuery = true)
			 Integer getTongTheVang(Long teamId ,String date , int limitTran); 
		 
		 

		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
}
