package com.webhuong.project.entity;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.MappedSuperclass;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)

@Configuration
@EnableJpaAuditing
public class BaseEntity {

	   @Column(name = "createddateone",updatable = false) 
	    @CreatedDate
	    private Date createddateone ;

	    @Column(name = "modifieddate")
	    @LastModifiedDate
	    private  Date modifieddate ;

	    @Column(name = "createdby" ,updatable = false)
	    @CreatedBy
	    private String createdby ;

	    @Column(name = "modifiedby")
	    @LastModifiedBy
	    private String modifiedby ;

		
	


		public Date getCreateddateone() {
			return createddateone;
		}

		public void setCreateddateone(Date createddateone) {
			this.createddateone = createddateone;
		}


	
		public Date getModifieddate() {
			return modifieddate;
		}

		public void setModifieddate(Date modifieddate) {
			this.modifieddate = modifieddate;
		}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getModifiedby() {
		return modifiedby;
	}

	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}

}
