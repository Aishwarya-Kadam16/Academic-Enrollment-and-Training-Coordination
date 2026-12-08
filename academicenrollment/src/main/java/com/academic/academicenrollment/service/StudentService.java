package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public Optional<Student > getStudentById(Integer studentId)
    {
        return studentRepository.findById(studentId );
    }

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    public Student updateStudent(Student  student, Integer studentId)
    {
        Optional<Student> optionalStudent;
        optionalStudent = studentRepository.findById(studentId);

        Student existingStudent = optionalStudent.orElseThrow();

        existingStudent.setName(student.getName());
        existingStudent.setPhoneNumber(student.getPhoneNumber());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setEducationBackground(student.getEducationBackground());

        return studentRepository.save(existingStudent);
    }

    public Student patchStudent(Student student , Integer studentId)
    {
        Optional<Student> optionalStudent;
        optionalStudent = studentRepository.findById(studentId);

        Student existingStudent = optionalStudent.orElseThrow();

        if(student.getName() != null)
        {
            existingStudent.setName(student.getName());
        }

        if(student.getPhoneNumber() != null)
        {
            existingStudent.setPhoneNumber(student.getPhoneNumber());
        }

        if(student.getEmail() != null)
        {
            existingStudent.setEmail(student.getEmail());
        }

        if(student.getEducationBackground() != null)
        {
            existingStudent.setEducationBackground(student.getEducationBackground());
        }

        return studentRepository.save(existingStudent);
    }

    public void deleteStudentById(Integer studentId)
    {
        studentRepository.deleteById(studentId);
    }

    public boolean existsStudentById(Integer studentId)
    {
        return studentRepository.existsById(studentId);
    }

    public Optional<Student > getStudentByEmail(String email)
    {
        return studentRepository.findByEmail(email);
    }

    public Optional<Student > getStudentByName(String name)
    {
        return studentRepository.findByName(name);
    }

    public boolean existsStudentByEmail(String email)
    {
        return studentRepository.existsByEmail(email);
    }


}
