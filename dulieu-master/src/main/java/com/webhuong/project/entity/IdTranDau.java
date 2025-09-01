package com.webhuong.project.entity;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IdTranDau")
public class IdTranDau {
	@Id
	@Basic(optional = false)
    @Column(name = "id",unique=true, nullable = false)
   	private Long id;
	
	
	
	
	
}
