package com.webhuong.project.entity;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import javax.persistence.*;
import java.util.Date;
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)


public class NimEntity {
	   

	    @Column(name = "createddate",updatable = false) 
	    @CreatedDate
	    private Date createddate ;

	    @Column(name = "modifieddate")
	    @LastModifiedDate
	    private  Date modifieddate ;

	    @Column(name = "createdby" ,updatable = false)
	    @CreatedBy
	    private String createdby ;

	    @Column(name = "modifiedby")
	    @LastModifiedBy
	    private String modifiedby ;


	    public Date getCreateddate() {
	        return createddate;
	    }

	    public void setCreateddate(Date createddate) {
	        this.createddate = createddate;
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
