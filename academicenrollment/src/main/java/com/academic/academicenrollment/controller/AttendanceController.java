package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Attendance;
import com.academic.academicenrollment.service.AttendanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Attendance> markAttendance(@RequestBody Attendance attendance,
                                                     @PathVariable Integer studentId,
                                                     @PathVariable Integer batchId)
    {
        Attendance attendance1 = attendanceService.markAttendance(attendance,studentId,batchId);
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance1);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Attendance>> getAllAttendance()
    {
        List<Attendance> attendanceList = attendanceService.getAllAttendance();
        return ResponseEntity.status(HttpStatus.OK).body(attendanceList);
    }

    @GetMapping("/get/{attendanceId}")
    public ResponseEntity<Attendance> getAttendanceById(@PathVariable Integer attendanceId)
    {
        Attendance attendance = attendanceService.getAttendanceById(attendanceId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(attendance);
    }

    @DeleteMapping("/delete/{attendanceId}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Integer attendanceId)
    {
        attendanceService.deleteAttendance(attendanceId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{attendanceId}")
    public ResponseEntity<Attendance> updateAttendance(@RequestBody Attendance attendance,
                                                       @PathVariable Integer attendanceId)
    {
        Attendance attendance1 = attendanceService.updateAttendance(attendance,attendanceId);
        return ResponseEntity.status(HttpStatus.OK).body(attendance1);
    }

    @PatchMapping("/patch/{attendanceId}")
    public ResponseEntity<Attendance> patchAttendance(@RequestBody Attendance attendance,
                                                      @PathVariable Integer attendanceId)
    {
        Attendance attendance1 = attendanceService.patchAttendance(attendance,attendanceId);
        return ResponseEntity.status(HttpStatus.OK).body(attendance1);
    }
}
