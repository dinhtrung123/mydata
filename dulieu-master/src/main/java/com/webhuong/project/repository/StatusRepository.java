package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.webhuong.project.entity.StatusEntity;

public interface StatusRepository extends JpaRepository<StatusEntity,Long>{
   Optional<StatusEntity> findByChieuDaiAndChieuRongAndElapsed(String chieuDai, String chieuRong, Integer e);
}
