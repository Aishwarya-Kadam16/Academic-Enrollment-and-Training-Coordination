package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.AttendanceRequestDTO;
import com.academic.academicenrollment.entity.Attendance;
import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.repository.AttendanceRepository;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService
{
    private AttendanceRepository attendanceRepository;
    private StudentRepository studentRepository;
    private BatchRepository batchRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             StudentRepository studentRepository,
                             BatchRepository batchRepository)
    {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.batchRepository = batchRepository;
    }

    public Attendance markAttendance(AttendanceRequestDTO attendanceRequestDTO,
                                     Integer studentId, Integer batchId)
    {
        Attendance attendance = new Attendance();
        Student student = studentRepository.findById(studentId).orElseThrow();
        Batch batch = batchRepository.findById(batchId).orElseThrow();

        attendance.setAttendanceDate(attendanceRequestDTO.getAttendanceDate());
        attendance.setAttendanceStatus(attendanceRequestDTO.getAttendanceStatus());
        attendance.setStudent(student);
        attendance.setBatch(batch);

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllAttendance()
    {
        List<Attendance> attendanceList = attendanceRepository.findAll();
        return attendanceList;
    }

    public Optional<Attendance> getAttendanceById(Integer attendanceId)
    {
        Optional<Attendance> attendance = attendanceRepository.findById(attendanceId);

        return attendance;
    }

    public void deleteAttendance(Integer attendanceId)
    {
        attendanceRepository.deleteById(attendanceId);
    }

    public Attendance updateAttendance(AttendanceRequestDTO attendanceRequestDTO ,Integer attendanceId)
    {
        Optional<Attendance> optionalAttendance = attendanceRepository.findById(attendanceId);

        Attendance existingAttendance = optionalAttendance.orElseThrow();

        existingAttendance.setAttendanceDate(attendanceRequestDTO.getAttendanceDate());
        existingAttendance.setAttendanceStatus(attendanceRequestDTO.getAttendanceStatus());

        return attendanceRepository.save(existingAttendance);
    }

    public Attendance patchAttendance(AttendanceRequestDTO attendanceRequestDTO ,Integer attendanceId)
    {
        Optional<Attendance> optionalAttendance = attendanceRepository.findById(attendanceId);
        Attendance existingAttendance = optionalAttendance.orElseThrow();

        if(attendanceRequestDTO.getAttendanceDate() != null)
        {
            existingAttendance.setAttendanceDate(attendanceRequestDTO.getAttendanceDate());
        }

        if(attendanceRequestDTO.getAttendanceStatus() != null)
        {
            existingAttendance.setAttendanceStatus(attendanceRequestDTO.getAttendanceStatus());
        }

        return attendanceRepository.save(existingAttendance);
    }
}
