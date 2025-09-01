package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.PlayerEntity;

@Repository
public interface PlayerRepository extends JpaRepository<PlayerEntity,Long> {

  // Optional<PlayerEntity> findByLeagueIdAndTeamId (Long leagueId , Long teamId);
}
