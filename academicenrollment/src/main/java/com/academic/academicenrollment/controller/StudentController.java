package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<Student> saveStudent(@RequestBody Student student)
    {
        Student student1 = studentService.registerStudent(student);


        return ResponseEntity.status(HttpStatus.CREATED).body(student1);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> findStudentById(@PathVariable int studentId)
    {
        Student student = studentService.getStudentById(studentId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> findAllStudents()
    {
        List<Student> studentList;
        studentList = studentService.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @PutMapping("/update/{studentId}")
    public ResponseEntity<Student> updateStudentById(@RequestBody Student student, @PathVariable int studentId)
    {
        Student student1 = studentService.updateStudent(student,studentId);
        return ResponseEntity.status(HttpStatus.OK).body(student1);
    }

    @PatchMapping("/patch/{studentId}")
    public ResponseEntity<Student> patchStudentById(@RequestBody Student student, @PathVariable int studentId)
    {
        Student student1 = studentService.patchStudent(student,studentId);
        return ResponseEntity.status(HttpStatus.OK).body(student1);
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
    public ResponseEntity<Student> findStudentByEmail(@PathVariable String studentEmail)
    {
        Student student = studentService.getStudentByEmail(studentEmail).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @GetMapping("/name/{studentName}")
    public ResponseEntity<Student> findStudentByName(@PathVariable String studentName)
    {
        Student student = studentService.getStudentByName(studentName).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @GetMapping("/exists/email/{studentEmail}")
    public ResponseEntity<Boolean> existsStudentByEmail(@PathVariable String studentEmail)
    {
        boolean exists = studentService.existsStudentByEmail(studentEmail);
        return ResponseEntity.status(HttpStatus.OK).body(exists);
    }

}
