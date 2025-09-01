package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.CountryEntity;

@Repository
public interface CountryRepository  extends JpaRepository<CountryEntity,Long> {
    

	Optional<CountryEntity> findByName(String name ) ;
	
	
}
