package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.LineupEntity;
import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.StartXIEntity;
@Repository
public interface StartXIRepository extends JpaRepository<StartXIEntity,Long> {
	
	Optional<StartXIEntity> findByLineupAndPlayer(LineupEntity lineupEntity ,  PlayerEntity playerEntity);

}
