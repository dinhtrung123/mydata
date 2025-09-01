package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.LeagueEntity;
@Repository
public interface LeagueRepostitory  extends JpaRepository<LeagueEntity,Long> {

}
