package com.webhuong.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.LeagueEntity;
@Repository
public interface FixtureRepository extends JpaRepository<FixtureEntity,Long> {
         
	
   @Query(value ="SELECT * FROM bongda.fixture f\r\n"
   		+ " where  CAST(f.createddate AS DATE) = '2022-06-21'",nativeQuery = true)
	List<FixtureEntity> getAllFixtureInDate ();
   
   
   @Query(value ="	select\r\n"
   		+ "  case\r\n"
   		+ "      when (a.team_id != ?1 ) then sum(a.goal_time)\r\n"
   		+ "      \r\n"
   		+ "  end as tongBanThungLuoi\r\n"
   		+ "from\r\n"
   		+ "  (select * from (\r\n"
   		+ "  select\r\n"
   		+ "    f.id ,f.createddate ,\r\n"
   		+ "    g.team_id ,\r\n"
   		+ "    g.goal_type,\r\n"
   		+ "    g.goal_time\r\n"
   		+ "  from\r\n"
   		+ "    bongda.fixture f\r\n"
   		+ "  inner join bongda.goal g on\r\n"
   		+ "    g.fixture_id = f.id\r\n"
   		+ "  inner join bongda.fixture_team ft on\r\n"
   		+ "    ft.fixtureid = f.id\r\n"
   		+ "  where\r\n"
   		+ "    ft.teamid = ?1 and CAST(f.createddate AS DATE) < '2022-06-21' \r\n"
   		+ "  order by\r\n"
   		+ "    f.createddate desc  \r\n"
   		+ "  limit 8) as a where  a.team_id != ?1) as a\r\n"
   		+ "group by\r\n"
   		+ "  a.team_id = ?1\r\n"
   		+ "	",nativeQuery = true)
   Integer getTongSoBanThungLuoi(Long teamId);
   
       
   
   @Query(value =" select\r\n"
   		+ "  case\r\n"
   		+ "      when (a.team_id = ?1 ) then sum(a.goal_time)\r\n"
   		+ "      \r\n"
   		+ "  end as tongbanghi\r\n"
   		+ "from\r\n"
   		+ "  (select * from (\r\n"
   		+ "  select\r\n"
   		+ "    f.id ,f.createddate ,\r\n"
   		+ "    g.team_id ,\r\n"
   		+ "    g.goal_type,\r\n"
   		+ "    g.goal_time\r\n"
   		+ "  from\r\n"
   		+ "    bongda.fixture f\r\n"
   		+ "  inner join bongda.goal g on\r\n"
   		+ "    g.fixture_id = f.id\r\n"
   		+ "  inner join bongda.fixture_team ft on\r\n"
   		+ "    ft.fixtureid = f.id\r\n"
   		+ "  where\r\n"
   		+ "    ft.teamid = ?1 and CAST(f.createddate AS DATE) < '2022-06-21' \r\n"
   		+ "  order by\r\n"
   		+ "    f.createddate desc  \r\n"
   		+ "  limit 8) as a where  a.team_id = ?1) as a\r\n"
   		+ "group by\r\n"
   		+ "  a.team_id = ?1",nativeQuery = true)
   Integer getTongSoBanGhi(Long teamId);
   
   
	   
}