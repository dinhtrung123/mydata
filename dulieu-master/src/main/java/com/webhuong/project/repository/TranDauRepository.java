package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.TranDauID;

@Repository
public interface TranDauRepository extends JpaRepository<TranDauID,Long>   {
   
}
