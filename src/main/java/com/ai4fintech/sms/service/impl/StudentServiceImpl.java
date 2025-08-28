package com.ai4fintech.sms.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ai4fintech.sms.StudentManagementSystemApplication;
import com.ai4fintech.sms.entity.Student;
import com.ai4fintech.sms.repository.StudentRepository;
import com.ai4fintech.sms.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentManagementSystemApplication studentManagementSystemApplication;
	
	private StudentRepository studentRepository;
	
	public StudentServiceImpl(StudentRepository studentRepository, StudentManagementSystemApplication studentManagementSystemApplication) {
		super();
		this.studentRepository = studentRepository;
		this.studentManagementSystemApplication = studentManagementSystemApplication;
	}

	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
		
	}

	@Override
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudentById(Long id) {
		studentRepository.deleteById(id);
	}

}
