package com.ai4fintech.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ai4fintech.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
