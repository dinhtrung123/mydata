package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.webhuong.project.entity.TeamTransfer;

@Repository
public interface TeamTransferRepository  extends JpaRepository<TeamTransfer,Long> {
 
}
