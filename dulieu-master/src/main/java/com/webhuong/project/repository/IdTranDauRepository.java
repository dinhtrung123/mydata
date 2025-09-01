package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.IdTranDau;
@Repository
public interface IdTranDauRepository extends JpaRepository<IdTranDau,Long> {
  
}
