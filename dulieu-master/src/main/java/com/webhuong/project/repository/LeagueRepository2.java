package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.LeagueEntity2;

@Repository
public interface LeagueRepository2 extends JpaRepository<LeagueEntity2,Long>{
       Optional<LeagueEntity2> findByName(String name) ;
}
