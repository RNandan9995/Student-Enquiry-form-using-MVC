package com.nandan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nandan.entity.Student_Enquiries;

@Repository
public interface StudentRepository extends JpaRepository<Student_Enquiries, String> {

}
