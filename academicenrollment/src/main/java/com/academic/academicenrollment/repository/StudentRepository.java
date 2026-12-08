package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer>
{

    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
    Optional<Student > findByName(String name);
}
