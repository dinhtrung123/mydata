package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.webhuong.project.entity.LineupEntity;
import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.SubstituteEntity;

public interface SubstituteRepository  extends JpaRepository<SubstituteEntity,Long> {
	
	Optional<SubstituteEntity> findByLineupAndPlayer(LineupEntity lineupEntity ,  PlayerEntity playerEntity);

}
