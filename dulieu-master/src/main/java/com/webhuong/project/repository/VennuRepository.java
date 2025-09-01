package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.VenueEntity;

@Repository
public interface VennuRepository extends  JpaRepository<VenueEntity,Long> {
  
	
	Optional<VenueEntity>  findByNameAndCity(String name , String city) ; 
	 
	
	
} 
