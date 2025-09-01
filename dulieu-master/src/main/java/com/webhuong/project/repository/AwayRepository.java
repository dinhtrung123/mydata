package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.AwayEntity;
import com.webhuong.project.entity.HomeEntity;
import com.webhuong.project.entity.TeamEntity2;

@Repository
public interface AwayRepository extends JpaRepository<AwayEntity,Long>  {
	Optional<AwayEntity> findByTeam(TeamEntity2 team );
}
