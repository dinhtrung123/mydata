package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.PeriodsEntity;
@Repository
public interface PeriodsRepository extends JpaRepository<PeriodsEntity,Long> {
	
	
	Optional<PeriodsEntity> findByFirstAndSecond(Long first, Long second) ;
	
        
}
