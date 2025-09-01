package com.webhuong.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.webhuong.project.entity.Student;




@Repository
public interface RepositoryStudent extends JpaRepository<Student,Long> {

}
