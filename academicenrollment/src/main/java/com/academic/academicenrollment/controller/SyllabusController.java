package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.SyllabusRequestDTO;
import com.academic.academicenrollment.dto.SyllabusResponseDTO;
import com.academic.academicenrollment.entity.Syllabus;
import com.academic.academicenrollment.service.SyllabusService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
    public ResponseEntity<SyllabusResponseDTO> createSyllabus(@Valid  @RequestBody SyllabusRequestDTO syllabusRequestDTO,
                                                   @PathVariable Integer courseId,
                                                   @PathVariable Integer trainerId)
    {
        Syllabus syllabus1 = syllabusService.createSyllabus(syllabusRequestDTO, courseId , trainerId);

        SyllabusResponseDTO syllabusResponseDTO = new SyllabusResponseDTO(syllabus1.getSyllabusId(),
                syllabus1.getTopicName(),syllabus1.getTopicOrder(),syllabus1.getCourse(),syllabus1.getTrainer());
        return ResponseEntity.status(HttpStatus.CREATED).body(syllabusResponseDTO);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<SyllabusResponseDTO>> getAllSyllabus()
    {
        List<Syllabus> syllabusList = syllabusService.getAllSyllabus();

        List<SyllabusResponseDTO> syllabusResponseDTOS = new ArrayList<>();

        for(Syllabus syllabus : syllabusList)
        {
            SyllabusResponseDTO syllabusResponseDTO = new SyllabusResponseDTO(syllabus.getSyllabusId(),
                    syllabus.getTopicName(),syllabus.getTopicOrder(),syllabus.getCourse(),
                    syllabus.getTrainer());

            syllabusResponseDTOS.add(syllabusResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(syllabusResponseDTOS);
    }

    @GetMapping("/get/{syllabusId}")
    public ResponseEntity<SyllabusResponseDTO> getSyllabusById(@PathVariable Integer syllabusId)
    {
        Syllabus syllabus = syllabusService.getSyllabusById(syllabusId).orElseThrow();

        SyllabusResponseDTO syllabusResponseDTO = new SyllabusResponseDTO(syllabus.getSyllabusId(),
                syllabus.getTopicName(),syllabus.getTopicOrder(),syllabus.getCourse(),
                syllabus.getTrainer());
        return ResponseEntity.status(HttpStatus.OK).body(syllabusResponseDTO);
    }

    @DeleteMapping("/delete/{syllabusId}")
    public ResponseEntity<Void> deleteSyllabus(@PathVariable Integer syllabusId)
    {
        syllabusService.deleteSyllabus(syllabusId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/put/{syllabusId}")
    public ResponseEntity<SyllabusResponseDTO> updateSyllabus(@Valid @RequestBody SyllabusRequestDTO syllabusRequestDTO ,
                                                   @PathVariable Integer syllabusId)
    {
        Syllabus syllabus = syllabusService.updateSyllabus(syllabusRequestDTO,syllabusId);

        SyllabusResponseDTO syllabusResponseDTO = new SyllabusResponseDTO(syllabus.getSyllabusId(),
                syllabus.getTopicName(),syllabus.getTopicOrder(),syllabus.getCourse(),
                syllabus.getTrainer());
        return ResponseEntity.status(HttpStatus.OK).body(syllabusResponseDTO);
    }

    @PatchMapping("/patch/{syllabusId}")
    public ResponseEntity<SyllabusResponseDTO> patchSyllabus(@RequestBody SyllabusRequestDTO syllabusRequestDTO ,
                                                  @PathVariable Integer syllabusId)
    {
        Syllabus syllabus = syllabusService.patchSyllabus(syllabusRequestDTO,syllabusId);

        SyllabusResponseDTO syllabusResponseDTO = new SyllabusResponseDTO(syllabus.getSyllabusId(),
                syllabus.getTopicName(),syllabus.getTopicOrder(),syllabus.getCourse(),
                syllabus.getTrainer());
        return ResponseEntity.status(HttpStatus.OK).body(syllabusResponseDTO);
    }

}
