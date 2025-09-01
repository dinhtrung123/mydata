package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.webhuong.project.entity.TimeEnity;

public interface TimeRepository extends JpaRepository<TimeEnity,Long>{
    Optional<TimeEnity> findByElapsedAndExtra(Integer elapsed , String extra);
}
