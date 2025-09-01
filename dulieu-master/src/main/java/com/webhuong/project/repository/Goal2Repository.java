package com.webhuong.project.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.GoalEntity2;
import com.webhuong.project.entity.TeamEntity2;
@Repository
public interface Goal2Repository  extends JpaRepository<GoalEntity2,Long> {
	         Optional<GoalEntity2> findByFixtureAndTeam(FixtureEntity2 fixture2 ,TeamEntity2 team2  );
	   
	        
}
