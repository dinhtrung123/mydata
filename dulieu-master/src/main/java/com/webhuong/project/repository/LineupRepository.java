package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.AssistEnity;
import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.LineupEntity;
import com.webhuong.project.entity.TeamEntity;

@Repository
public interface LineupRepository extends  JpaRepository<LineupEntity,Long> {
	Optional<LineupEntity> findByFormationAndFixtureAndTeam(String formation , FixtureEntity fixture,TeamEntity team);

}
