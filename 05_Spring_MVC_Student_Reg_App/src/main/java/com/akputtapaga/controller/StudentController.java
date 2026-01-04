package com.akputtapaga.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.akputtapaga.binding.Student;
import com.akputtapaga.entity.StudentEntity;
import com.akputtapaga.repository.StudentRepository;

@Controller
public class StudentController {
	
	@Autowired
	private StudentRepository studentRepo;
	
	private void loadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("Java");
		coursesList.add("Python");
		coursesList.add("GO");
		coursesList.add("C++ ");
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");	
		Student student = new Student();
		model.addAttribute("courses", coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("student", student);
	}

	@GetMapping("/")
	private String loadForm(Model model) {
		loadFormData(model);
		return "index";
	}
	
	@PostMapping("/save")
	public String handleSubmit(Student student, Model model) {
		System.out.println(student);
		StudentEntity entity = new StudentEntity();
		entity.setTimings(Arrays.toString(student.getTimings()));
		BeanUtils.copyProperties(student, entity);
		studentRepo.save(entity);
		model.addAttribute("msg", "Student details saved");
		loadFormData(model);
		return "index";
	}
	
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		List<StudentEntity> studentsList = studentRepo.findAll();
		model.addAttribute("students", studentsList);
		loadFormData(model);
		return "data";
	}
	
}


























