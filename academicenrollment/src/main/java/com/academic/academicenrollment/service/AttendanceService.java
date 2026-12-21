package com.academic.academicenrollment.service;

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

    public Attendance markAttendance(Attendance attendance,
                                     Integer studentId, Integer batchId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Batch batch = batchRepository.findById(batchId).orElseThrow();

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

    public Attendance updateAttendance(Attendance attendance ,Integer attendanceId)
    {
        Optional<Attendance> optionalAttendance = attendanceRepository.findById(attendanceId);

        Attendance existingAttendance = optionalAttendance.orElseThrow();

        existingAttendance.setAttendanceDate(attendance.getAttendanceDate());
        existingAttendance.setAttendanceStatus(attendance.getAttendanceStatus());

        return attendanceRepository.save(existingAttendance);
    }

    public Attendance patchAttendance(Attendance attendance ,Integer attendanceId)
    {
        Optional<Attendance> optionalAttendance = attendanceRepository.findById(attendanceId);
        Attendance existingAttendance = optionalAttendance.orElseThrow();

        if(attendance.getAttendanceDate() != null)
        {
            existingAttendance.setAttendanceDate(attendance.getAttendanceDate());
        }

        if(attendance.getAttendanceStatus() != null)
        {
            existingAttendance.setAttendanceStatus(attendance.getAttendanceStatus());
        }

        return attendanceRepository.save(existingAttendance);
    }
}
