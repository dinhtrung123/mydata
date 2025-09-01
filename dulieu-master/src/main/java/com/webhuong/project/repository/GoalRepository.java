package com.webhuong.project.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.GoalEntity;
import com.webhuong.project.entity.TeamEntity;
@Repository
public interface GoalRepository  extends JpaRepository<GoalEntity,Long> {
// @Query(value ="select * from bongda.goal g where g.goal_time = ?1 and \r\n"
//	+ "g.goal_type = ?2 and " + "g.full_time = ?3 and " +"g.goal_haif = ?4",nativeQuery = true)
  Optional<GoalEntity> findByFixtureAndTeam(
		 FixtureEntity fixture ,TeamEntity team  );
 

   
}
