package com.akputtapaga.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akputtapaga.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer>{

}
