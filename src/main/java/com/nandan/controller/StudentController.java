package com.nandan.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nandan.entity.Student;
import com.nandan.service.StudentService;

@Controller
public class StudentController {

	public StudentService service;
	
	@GetMapping("/")
	public String loadIndexPage(Model model) {

		Student stuobj = new Student();
		model.addAttribute("student", stuobj);
		return "index";
	}

	@PostMapping("/save")
	public String saveStudent(Student s, Model model) {
		
		model.addAttribute("msg", "Recoed Saved..!");
		service.saveStudent(s);
		return "index";
	}
}
