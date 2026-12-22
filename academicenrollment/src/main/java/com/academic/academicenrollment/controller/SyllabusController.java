package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Syllabus;
import com.academic.academicenrollment.service.SyllabusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/syllabus")
public class SyllabusController
{
    private SyllabusService syllabusService;

    public SyllabusController(SyllabusService syllabusService)
    {
        this.syllabusService = syllabusService;
    }

    @PostMapping("/post/{courseId}/{trainerId}")
    public ResponseEntity<Syllabus> createSyllabus(@RequestBody Syllabus syllabus,
                                                   @PathVariable Integer courseId,
                                                   @PathVariable Integer trainerId)
    {
        Syllabus syllabus1 = syllabusService.createSyllabus(syllabus, courseId , trainerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(syllabus1);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Syllabus>> getAllSyllabus()
    {
        List<Syllabus> syllabusList = syllabusService.getAllSyllabus();
        return ResponseEntity.status(HttpStatus.OK).body(syllabusList);
    }

    @GetMapping("/get/{syllabusId}")
    public ResponseEntity<Syllabus> getSyllabusById(@PathVariable Integer syllabusId)
    {
        Syllabus syllabus = syllabusService.getSyllabusById(syllabusId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(syllabus);
    }

    @DeleteMapping("/delete/{syllabusId}")
    public ResponseEntity<Void> deleteSyllabus(@PathVariable Integer syllabusId)
    {
        syllabusService.deleteSyllabus(syllabusId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/put/{syllabusId}")
    public ResponseEntity<Syllabus> updateSyllabus(@RequestBody Syllabus syllabus ,
                                                   @PathVariable Integer syllabusId)
    {
        Syllabus syllabus1 = syllabusService.updateSyllabus(syllabus,syllabusId);
        return ResponseEntity.status(HttpStatus.OK).body(syllabus1);
    }

    @PatchMapping("/patch/{syllabusId}")
    public ResponseEntity<Syllabus> patchSyllabus(@RequestBody Syllabus syllabus ,
                                                  @PathVariable Integer syllabusId)
    {
        Syllabus syllabus1 = syllabusService.patchSyllabus(syllabus,syllabusId);
        return ResponseEntity.status(HttpStatus.OK).body(syllabus1);
    }

}
