package com.webhuong.project.repository;

import com.webhuong.project.entity.TeamSeasonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeamSeasonRepository extends JpaRepository<TeamSeasonEntity,Long> {

    Optional<TeamSeasonEntity> findByTeamIdAndSeasonId(Long TeamId , Long seasonId) ;
}
