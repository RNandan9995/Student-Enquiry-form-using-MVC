package com.nandan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class Student {

	private String name;
	private String email;
	private String gender;
	private String course;
	private String[] timings;

}
