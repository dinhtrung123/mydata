package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.StatisticEntity;

@Repository
public interface StatisticRepository extends JpaRepository<StatisticEntity,Long> {
   
	//Optional<StatisticEntity> findByFixtureAndTeamAndValueAndType(FixtureEntity fixture ,TeamEntity team,String  value,String  type  );
	
	 @Query(value ="select\r\n"
	 		+ "  case\r\n"
	 		+ "      when (a.team_id = ?1 ) then sum(a.corner_kicks)\r\n"
	 		+ "      \r\n"
	 		+ "  end as ghiphatgoc\r\n"
	 		+ "from\r\n"
	 		+ "  (select * from (\r\n"
	 		+ "  select\r\n"
	 		+ "    f.id ,f.createddate ,\r\n"
	 		+ "    s.team_id ,\r\n"
	 		+ "    s.corner_kicks \r\n"
	 		+ "  from\r\n"
	 		+ "    bongda.fixture f\r\n"
	 		+ "  inner join bongda.statistic s  on\r\n"
	 		+ "    s.fixture_id = f.id\r\n"
	 		+ "  inner join bongda.fixture_team ft on\r\n"
	 		+ "    ft.fixtureid = f.id\r\n"
	 		+ "  where\r\n"
	 		+ "    ft.teamid = ?1 and CAST(f.createddate AS DATE) < '2022-06-21' \r\n"
	 		+ "  order by\r\n"
	 		+ "    f.createddate desc  \r\n"
	 		+ "  limit 8) as a where  a.team_id = ?1) as a\r\n"
	 		+ "group by\r\n"
	 		+ "  a.team_id = ?1",nativeQuery = true)
	Integer getTongghiPhatGoc(Long teamId); 
	
	 
	 @Query(value ="select\r\n"
	 		+ "	case\r\n"
	 		+ "			when (a.team_id != ?1 ) then sum(a.corner_kicks)\r\n"
	 		+ "			\r\n"
	 		+ "	end as biphatgoc\r\n"
	 		+ "from\r\n"
	 		+ "	(select * from (\r\n"
	 		+ "	select\r\n"
	 		+ "		f.id ,f.createddate ,\r\n"
	 		+ "		s.team_id ,\r\n"
	 		+ "		s.corner_kicks \r\n"
	 		+ "	from\r\n"
	 		+ "		bongda.fixture f\r\n"
	 		+ "	inner join bongda.statistic s  on\r\n"
	 		+ "		s.fixture_id = f.id\r\n"
	 		+ "	inner join bongda.fixture_team ft on\r\n"
	 		+ "		ft.fixtureid = f.id\r\n"
	 		+ "	where\r\n"
	 		+ "		ft.teamid = ?1 and CAST(f.createddate AS DATE) < '2022-06-21' \r\n"
	 		+ "	order by\r\n"
	 		+ "		f.createddate desc  \r\n"
	 		+ "	limit 8) as a where  a.team_id != ?1) as a\r\n"
	 		+ "group by\r\n"
	 		+ "	a.team_id = ?1    ",nativeQuery = true)
	 Integer getTongBiPhatGoc(Long teamId); 
}
