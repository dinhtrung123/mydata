package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.AssistEnity;
@Repository
public interface AssistRepository extends JpaRepository<AssistEnity,Long> {
    Optional<AssistEnity> findByName(String name);

}
