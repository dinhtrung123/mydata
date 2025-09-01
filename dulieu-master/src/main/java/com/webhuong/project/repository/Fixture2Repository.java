package com.webhuong.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.FixtureEntity2;
@Repository
public interface Fixture2Repository  extends JpaRepository<FixtureEntity2,Long> {
	Optional<FixtureEntity2> findById(Long id);
	
    FixtureEntity2  findTopByOrderByIdDesc() ;
    
    @Query(value ="SELECT *  FROM  bongda.fixture2 f  WHERE id < ?1 and id > ?2 ORDER BY ID  LIMIT 1",nativeQuery = true)
    Optional<FixtureEntity2>  findByIdTrongKhoang( long k1  , long  k2 ) ;
    
    
    
    @Query(value ="SELECT * FROM bongda.fixture2 f  ORDER BY ID DESC LIMIT 1",nativeQuery = true)
	FixtureEntity2 getFixtureEnd ();




 @Query(value ="SELECT * FROM bongda.fixture2 f\r\n"
	   		+ " where  CAST(f.createddate AS DATE) = ?1",nativeQuery = true)
		List<FixtureEntity2> getAllFixtureInDate (String date);

 @Query(value ="	select\r\n"
 		+ "  case\r\n"
 		+ "      when (a.team_id != ?1 ) then sum(a.goal_time)\r\n"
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
 		+ "	g.team_id ,\r\n"
 		+ "	g.goal_type,\r\n"
 		+ "	g.goal_time\r\n"
 		+ "from\r\n"
 		+ "	bongda.fixture2 f\r\n"
 		+ "inner join bongda.goals2 g on\r\n"
 		+ "	g.fixture_id = f.id\r\n"
 		+ "inner join bongda.fixture2_team2 ft on\r\n"
 		+ "	ft.fixtureid = f.id\r\n"
 		+ "where\r\n"
 		+ "	ft.teamid = ?1\r\n"
 		+ "	and cast(f.createddate as DATE) < ?2\r\n"
 		+ " ) as a\r\n"
 		+ "where\r\n"
 		+ "a.team_id != ?1\r\n"
 		+ "order by\r\n"
 		+ "    a.createddate desc\r\n"
 		+ "limit ?3) as a\r\n"
 		+ "group by\r\n"
 		+ "  a.team_id = ?1"
	   		+ "	",nativeQuery = true)
	   Integer getTongSoBanThungLuoi(Long teamId ,String date , int limit );
 
 
 
 @Query(value ="  select\r\n"
 		+ "  case\r\n"
 		+ "      when (a.team_id = ?1 ) then sum(a.goal_time)\r\n"
 		+ "      \r\n"
 		+ "  end as tongbanghi\r\n"
 		+ "from\r\n"
 		+ "  (select\r\n"
 		+ "	*\r\n"
 		+ "from\r\n"
 		+ "	(\r\n"
 		+ "	select\r\n"
 		+ "		f.id ,\r\n"
 		+ "		f.createddate ,\r\n"
 		+ "		g.team_id ,\r\n"
 		+ "		g.goal_type,\r\n"
 		+ "		g.goal_time\r\n"
 		+ "	from\r\n"
 		+ "		bongda.fixture2 f\r\n"
 		+ "	inner join bongda.goals2 g on\r\n"
 		+ "		g.fixture_id = f.id\r\n"
 		+ "	inner join bongda.fixture2_team2 ft on\r\n"
 		+ "		ft.fixtureid = f.id\r\n"
 		+ "	where\r\n"
 		+ "		ft.teamid = ?1\r\n"
 		+ "		and cast(f.createddate as DATE) < ?2\r\n"
 		+ ") as a\r\n"
 		+ "where\r\n"
 		+ "	a.team_id = ?1\r\n"
 		+ "order by\r\n"
 		+ "	a.createddate desc\r\n"
 		+ "limit ?3) as a\r\n"
 		+ "group by\r\n"
 		+ "  a.team_id = ?1",nativeQuery = true)
	   Integer getTongSoBanGhi(Long teamId ,String date , int limitTran );
 
 
 
 @Query(value ="\r\n"
 		+ "		select\r\n"
 		+ "  count(*)\r\n"
 		+ "from\r\n"
 		+ "\r\n"
 		+ "(select\r\n"
 		+ "	* ,\r\n"
 		+ "	sum(b.goal_time) as tongsoban\r\n"
 		+ "from\r\n"
 		+ "	(\r\n"
 		+ "	select\r\n"
 		+ "		f.id ,\r\n"
 		+ "		f.createddate ,\r\n"
 		+ "		g.team_id ,\r\n"
 		+ "		g.goal_type,\r\n"
 		+ "		g.goal_time\r\n"
 		+ "	from\r\n"
 		+ "		bongda.fixture2 f\r\n"
 		+ "	inner join bongda.goals2 g on\r\n"
 		+ "		g.fixture_id = f.id\r\n"
 		+ "	inner join bongda.away a on\r\n"
 		+ "		a.id = f.away_id\r\n"
 		+ "	inner join bongda.home h on\r\n"
 		+ "		h.id = f.home_id\r\n"
 		+ "	where \r\n"
 		+ "		h.team_id = ?1\r\n"
 		+ "		and a.team_id = ?2\r\n"
 		+ "		or h.team_id = ?2 \r\n"
 		+ "		and a.team_id = ?1 ) as b where cast(b.createddate as DATE) < ?3  group by b.id) as c",nativeQuery = true)
  Integer getTongSoTranDoiDau(Long home ,Long away , String date );
 
 
 
 
 @Query(value ="select\r\n"
 		+ "  SUM(if(c.tongsoban > ?4 , 1, 0)) AS tongsotrantrenba\r\n"
 		+ "from\r\n"
 		+ "\r\n"
 		+ "(select\r\n"
 		+ "	* ,\r\n"
 		+ "	sum(b.goal_time) as tongsoban\r\n"
 		+ "from\r\n"
 		+ "	(\r\n"
 		+ "	select\r\n"
 		+ "		f.id ,\r\n"
 		+ "		f.createddate ,\r\n"
 		+ "		g.team_id ,\r\n"
 		+ "		g.goal_type,\r\n"
 		+ "		g.goal_time\r\n"
 		+ "	from\r\n"
 		+ "		bongda.fixture2 f\r\n"
 		+ "	inner join bongda.goals2 g on\r\n"
 		+ "		g.fixture_id = f.id\r\n"
 		+ "	inner join bongda.away a on\r\n"
 		+ "		a.id = f.away_id\r\n"
 		+ "	inner join bongda.home h on\r\n"
 		+ "		h.id = f.home_id\r\n"
 		+ "	where \r\n"
 		+ "		h.team_id = ?1\r\n"
 		+ "		and a.team_id = ?2\r\n"
 		+ "		or h.team_id = ?2 \r\n"
 		+ "		and a.team_id = ?1 ) as b where cast(b.createddate as DATE) < ?3  group by b.id) as c",nativeQuery = true)
  Integer getTongSoTranGhiBanDoiDau(Long home ,Long away , String date , int limit );
 
 
 
 @Query(value ="select\r\n"
 		+ "	count(*)\r\n"
 		+ "from\r\n"
 		+ "	(\r\n"
 		+ "	select\r\n"
 		+ "		* ,\r\n"
 		+ "		sum(b.goal_time) as tongsoban\r\n"
 		+ "	from\r\n"
 		+ "		(\r\n"
 		+ "		select\r\n"
 		+ "			f.id ,\r\n"
 		+ "			f.createddate ,\r\n"
 		+ "			g.team_id ,\r\n"
 		+ "			g.goal_type,\r\n"
 		+ "			g.goal_time\r\n"
 		+ "		from\r\n"
 		+ "			bongda.fixture2 f\r\n"
 		+ "		inner join bongda.goals2 g on\r\n"
 		+ "			g.fixture_id = f.id\r\n"
 		+ "		inner join bongda.away a on\r\n"
 		+ "			a.id = f.away_id\r\n"
 		+ "		inner join bongda.home h on\r\n"
 		+ "			h.id = f.home_id\r\n"
 		+ "		where\r\n"
 		+ "			h.team_id = ?1\r\n"
 		+ "			and a.team_id = ?2\r\n"
 		+ "			or h.team_id = ?2\r\n"
 		+ "			and a.team_id = ?1 ) as b where cast(b.createddate as DATE) < ?3  group by b.id) as c",nativeQuery = true)
  Integer getTongSoTranPhatGoc(Long home ,Long away , String date  );
 
 
 
 @Query(value ="select\r\n"
 		+ "  SUM(if(c.tongsotranghigoc > ?4 , 1, 0)) AS tongsotrantrenba\r\n"
 		+ "from\r\n"
 		+ "\r\n"
 		+ "(select\r\n"
 		+ "	* ,\r\n"
 		+ "	sum(b.corner_kicks) as tongsotranghigoc\r\n"
 		+ "from\r\n"
 		+ "	(select\r\n"
 		+ "	f.id ,\r\n"
 		+ "	f.createddate ,\r\n"
 		+ "	s.team_id ,\r\n"
 		+ "	s.corner_kicks\r\n"
 		+ "from\r\n"
 		+ "	bongda.fixture2 f\r\n"
 		+ "inner join bongda.statistic2 s on\r\n"
 		+ "	s.fixture_id = f.id\r\n"
 		+ "inner join bongda.away a on\r\n"
 		+ "		a.id = f.away_id\r\n"
 		+ "inner join bongda.home h on\r\n"
 		+ "		h.id = f.home_id\r\n"
 		+ "where \r\n"
 		+ "		h.team_id = ?1\r\n"
 		+ "	and a.team_id = ?2\r\n"
 		+ "	or h.team_id = ?2\r\n"
 		+ "	and a.team_id = ?1) as b where cast(b.createddate as DATE) < ?3  group by b.id) as c",nativeQuery = true)
  Integer getTongTranGhiPhatGoc(Long home ,Long away , String date ,int limit );
 

 
 
 @Query(value ="select f.* from bongda.fixture2 f\r\n"
 		+ "inner join bongda.fixture2_team2 ft on\r\n"
 		+ "    ft.fixtureid = f.id\r\n"
 		+ "where  ft.teamid = ?1 and CAST(f.createddate AS DATE) < ?2    order by  f.createddate desc  limit ?3",nativeQuery = true)
 List<FixtureEntity2>  getTranDauThanhTich(Long teamId , String date ,int limit );
  
 
 
 @Query(value ="  select   f.id , g.goal_time ,s.corner_kicks ,f.createddate ,t.name   from  bongda.fixture2 f \r\n"
 		+ "   	inner join bongda.fixture2_team2 ft on ft.fixtureid = f.id\r\n"
 		+ "	inner join bongda.team2 t on ft.teamid = t.id\r\n"
 		+ "    inner join bongda.goals2 g on (g.fixture_id  = f.id and g.team_id  = t.id  )  \r\n"
 		+ "    inner join bongda.statistic2 s  on  (f.id  = s.fixture_id and s.team_id  = g.team_id ) \r\n"
 		+ "	 where ft.teamid  = ?1 and f.id = ?2 and  cast(f.createddate as DATE) < ?3 ORDER by f.createddate  desc \r\n"
 		+ " limit ?4",nativeQuery = true)
	 List<Object[]>  getTranDauThongKeThanhTich(Long teamId ,Long id , String date ,int limit );
 
 
 
 @Query(value ="	select\r\n"
 		+ "	*\r\n"
 		+ "	from\r\n"
 		+ "		bongda.fixture2 f\r\n"
 		+ "\r\n"
 		+ "	inner join bongda.away a on\r\n"
 		+ "		a.id = f.away_id\r\n"
 		+ "	inner join bongda.home h on\r\n"
 		+ "		h.id = f.home_id\r\n"
 		+ "	where \r\n"
 		+ "		h.team_id = ?1\r\n"
 		+ "		and a.team_id = ?2\r\n"
 		+ "		or h.team_id = ?2\r\n"
 		+ "		and a.team_id = ?1\r\n"
 		+ "    and\r\n"
 		+ "   cast(f.createddate as DATE) < ?3  ORDER by f.createddate  desc  \r\n"
 		+ " limit ?4",nativeQuery = true)
	 List<FixtureEntity2>  getTranDauDoiDau(Long home , Long away , String date,int limit );

 
 
 
    
    
    
    
    @Query(value =" select f.id , s.corner_kicks  from  bongda.fixture2 f \r\n"
    		+ "    inner join bongda.statistic2 s  on f.id  = s.fixture_id \r\n"
    		+ "    where  f.id = 2423463",nativeQuery = true)
		 List<Object[]>  vidu();
	 
	 
}
