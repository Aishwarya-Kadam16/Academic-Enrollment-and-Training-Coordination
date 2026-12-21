package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Attendance;
import com.academic.academicenrollment.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService
{
    private AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository)
    {
        this.attendanceRepository = attendanceRepository;
    }

    public Attendance markAttendance(Attendance attendance)
    {
        Attendance attendance1 = attendanceRepository.save(attendance);
        return attendance1;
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
