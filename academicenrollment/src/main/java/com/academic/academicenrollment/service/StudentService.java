package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.StudentRequestDTO;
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

    public Student registerStudent(StudentRequestDTO studentRequestDTO)
    {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setPhoneNumber(studentRequestDTO.getPhoneNumber());
        student.setEducationBackground(studentRequestDTO.getEducationBackground());
        student.setStudentStatus("PENDING");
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

    public Student updateStudent(StudentRequestDTO studentRequestDTO, Integer studentId)
    {
        Optional<Student> optionalStudent;
        optionalStudent = studentRepository.findById(studentId);

        Student existingStudent = optionalStudent.orElseThrow();

        existingStudent.setName(studentRequestDTO.getName());
        existingStudent.setPhoneNumber(studentRequestDTO.getPhoneNumber());
        existingStudent.setEmail(studentRequestDTO.getEmail());
        existingStudent.setEducationBackground(studentRequestDTO.getEducationBackground());

        return studentRepository.save(existingStudent);
    }

    public Student patchStudent(StudentRequestDTO studentRequestDTO , Integer studentId)
    {
        Optional<Student> optionalStudent;
        optionalStudent = studentRepository.findById(studentId);

        Student existingStudent = optionalStudent.orElseThrow();

        if(studentRequestDTO.getName() != null)
        {
            existingStudent.setName(studentRequestDTO.getName());
        }

        if(studentRequestDTO.getPhoneNumber() != null)
        {
            existingStudent.setPhoneNumber(studentRequestDTO.getPhoneNumber());
        }

        if(studentRequestDTO.getEmail() != null)
        {
            existingStudent.setEmail(studentRequestDTO.getEmail());
        }

        if(studentRequestDTO.getEducationBackground() != null)
        {
            existingStudent.setEducationBackground(studentRequestDTO.getEducationBackground());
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
