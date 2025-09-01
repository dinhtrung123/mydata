package com.webhuong.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.Bet;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.ValueEntity;
@Repository
public interface ValueRepository  extends JpaRepository<ValueEntity,Long> {

	List<ValueEntity> findByBetAndFixture(  Bet bet ,FixtureEntity2 fixture );
	
	
	
	
}
