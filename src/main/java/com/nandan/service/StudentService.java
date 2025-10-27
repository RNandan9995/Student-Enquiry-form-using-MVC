package com.nandan.service;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.nandan.entity.Student;
import com.nandan.entity.Student_Enquiries;
import com.nandan.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository repo;

	public boolean saveStudent(Student student) {
		System.out.println(student);
		Student_Enquiries entity = new Student_Enquiries();
		BeanUtils.copyProperties(student, entity);
		// repo.save(se);
		System.out.println(entity);
		return false;
	}

}
