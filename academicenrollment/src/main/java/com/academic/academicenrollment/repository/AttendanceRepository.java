package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer>
{
}
