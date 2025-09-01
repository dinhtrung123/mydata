package com.webhuong.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.webhuong.project.entity.AssistEnity;
import com.webhuong.project.entity.PlayerEntity;
import com.webhuong.project.entity.TransferEntity;

public interface TransferRepository extends JpaRepository<TransferEntity,Long>{
   
	Optional<TransferEntity> findByPlayerAndTypeAndDate( PlayerEntity player , String type,String date );
}
