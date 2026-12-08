package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.StudentRequestDTO;

import com.academic.academicenrollment.dto.StudentResponseDTO;
import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/students")
public class StudentController
{
    private StudentService studentService;
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> saveStudent(@Valid  @RequestBody StudentRequestDTO studentRequestDTO)
    {
        Student student1 = studentService.registerStudent(studentRequestDTO);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student1.getStudentId(),student1.getName(),student1.getEmail(),
                student1.getPhoneNumber(),student1.getStudentStatus(),student1.getEducationBackground()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponseDTO);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentResponseDTO> findStudentById(@PathVariable int studentId)
    {
        Student student = studentService.getStudentById(studentId).orElseThrow();
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student.getStudentId(),student.getName(),student.getEmail(),
                student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
        );
        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> findAllStudents()
    {
        List<Student> studentList;
        studentList = studentService.getAllStudents();

        List<StudentResponseDTO> studentResponseDTOS = new ArrayList<>();
        for(Student student : studentList)
        {
            StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                    student.getStudentId(),student.getName(),student.getEmail(),
                    student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
            );
            studentResponseDTOS.add(studentResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTOS);
    }

    @PutMapping("/update/{studentId}")
    public ResponseEntity<StudentResponseDTO> updateStudentById(@Valid @RequestBody StudentRequestDTO studentRequestDTO,
                                                     @PathVariable int studentId)
    {
        Student student = studentService.updateStudent(studentRequestDTO,studentId);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student.getStudentId(),student.getName(),student.getEmail(),
                student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
        );

        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTO);
    }

    @PatchMapping("/patch/{studentId}")
    public ResponseEntity<StudentResponseDTO> patchStudentById(@RequestBody StudentRequestDTO studentRequestDTO, @PathVariable int studentId)
    {
        Student student = studentService.patchStudent(studentRequestDTO,studentId);
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student.getStudentId(),student.getName(),student.getEmail(),
                student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
        );
        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTO);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable int studentId)
    {
        studentService.deleteStudentById(studentId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/exists/{studentId}")
    public ResponseEntity<Boolean> existsStudentById(@PathVariable int studentId)
    {
        boolean exists = studentService.existsStudentById(studentId);
        return ResponseEntity.status(HttpStatus.OK).body(exists);
    }

    @GetMapping("/email/{studentEmail}")
    public ResponseEntity<StudentResponseDTO> findStudentByEmail(@PathVariable String studentEmail)
    {
        Student student = studentService.getStudentByEmail(studentEmail).orElseThrow();

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student.getStudentId(),student.getName(),student.getEmail(),
                student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
        );

        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTO);
    }

    @GetMapping("/name/{studentName}")
    public ResponseEntity<StudentResponseDTO> findStudentByName(@PathVariable String studentName)
    {
        Student student = studentService.getStudentByName(studentName).orElseThrow();

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO(
                student.getStudentId(),student.getName(),student.getEmail(),
                student.getPhoneNumber(),student.getStudentStatus(),student.getEducationBackground()
        );
        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDTO);
    }

    @GetMapping("/exists/email/{studentEmail}")
    public ResponseEntity<Boolean> existsStudentByEmail(@PathVariable String studentEmail)
    {
        boolean exists = studentService.existsStudentByEmail(studentEmail);
        return ResponseEntity.status(HttpStatus.OK).body(exists);
    }

}
