package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.AttendanceRequestDTO;
import com.academic.academicenrollment.dto.AttendanceResponseDTO;
import com.academic.academicenrollment.entity.Attendance;
import com.academic.academicenrollment.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController
{
    private AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService)
    {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/post/{studentId}/{batchId}")
    public ResponseEntity<AttendanceResponseDTO> markAttendance(@Valid @RequestBody AttendanceRequestDTO attendanceRequestDTO,
                                                     @PathVariable Integer studentId,
                                                     @PathVariable Integer batchId)
    {
        Attendance attendance1 = attendanceService.markAttendance(attendanceRequestDTO,studentId,batchId);

        AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO(attendance1.getAttendanceId(),
                attendance1.getAttendanceDate(),attendance1.getAttendanceStatus(),attendance1.getStudent(),
                attendance1.getBatch());
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceResponseDTO);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<AttendanceResponseDTO>> getAllAttendance()
    {
        List<Attendance> attendanceList = attendanceService.getAllAttendance();

        List<AttendanceResponseDTO> attendanceResponseDTOS = new ArrayList<>();

        for(Attendance attendance1 : attendanceList)
        {
            AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO(attendance1.getAttendanceId(),
                    attendance1.getAttendanceDate(),attendance1.getAttendanceStatus(),attendance1.getStudent(),
                    attendance1.getBatch());

            attendanceResponseDTOS.add(attendanceResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(attendanceResponseDTOS);
    }

    @GetMapping("/get/{attendanceId}")
    public ResponseEntity<AttendanceResponseDTO> getAttendanceById(@PathVariable Integer attendanceId)
    {
        Attendance attendance = attendanceService.getAttendanceById(attendanceId).orElseThrow();

        AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO(attendance.getAttendanceId(),
                attendance.getAttendanceDate(),attendance.getAttendanceStatus(), attendance.getStudent(),
                attendance.getBatch());
        return ResponseEntity.status(HttpStatus.OK).body(attendanceResponseDTO);
    }

    @DeleteMapping("/delete/{attendanceId}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Integer attendanceId)
    {
        attendanceService.deleteAttendance(attendanceId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{attendanceId}")
    public ResponseEntity<AttendanceResponseDTO> updateAttendance(@Valid @RequestBody AttendanceRequestDTO attendanceRequestDTO,
                                                       @PathVariable Integer attendanceId)
    {
        Attendance attendance1 = attendanceService.updateAttendance(attendanceRequestDTO,attendanceId);

        AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO(attendance1.getAttendanceId(),
                attendance1.getAttendanceDate(),attendance1.getAttendanceStatus(),attendance1.getStudent(),
                attendance1.getBatch());
        return ResponseEntity.status(HttpStatus.OK).body(attendanceResponseDTO);
    }

    @PatchMapping("/patch/{attendanceId}")
    public ResponseEntity<AttendanceResponseDTO> patchAttendance(@RequestBody AttendanceRequestDTO attendanceRequestDTO,
                                                      @PathVariable Integer attendanceId)
    {
        Attendance attendance1 = attendanceService.patchAttendance(attendanceRequestDTO,attendanceId);

        AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO(attendance1.getAttendanceId(),
                attendance1.getAttendanceDate(),attendance1.getAttendanceStatus(),attendance1.getStudent(),
                attendance1.getBatch());
        return ResponseEntity.status(HttpStatus.OK).body(attendanceResponseDTO);
    }
}
