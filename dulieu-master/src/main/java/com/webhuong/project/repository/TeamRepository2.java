package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.TeamEntity2;
@Repository
public interface TeamRepository2 extends JpaRepository<TeamEntity2,Long> {
	Optional<TeamEntity2> findByNameAndLogo(String name , String logo );
	
}
