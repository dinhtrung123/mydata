package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.SeasonEntity;
@Repository
public interface SeasonRepository extends JpaRepository<SeasonEntity,Long> {

    Optional<SeasonEntity> findByYear(Integer year);
	
	@Query(
			  value = "select s.* from  season s inner join league_season ls  on s.id = ls.seasonid inner join league l on l.id = ls.leagueid  where l.id   = ?1", 
			  nativeQuery = true)
	Optional<SeasonEntity> findByNameLeague(Integer year);
	
	
	Optional<SeasonEntity> findByCurrentAndEndAndStartAndYear(Boolean cInteger , String end , String start ,Integer year);
	
}
