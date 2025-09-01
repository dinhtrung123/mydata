package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.EventEntity;

@Repository
public interface EventRepository   extends JpaRepository<EventEntity,Long>  {
  Optional<EventEntity> findByCommentsAndDetailAndType(String comments ,String detail, String type );
}
