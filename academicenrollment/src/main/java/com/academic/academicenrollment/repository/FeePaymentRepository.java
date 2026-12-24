package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.FeePayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeePaymentRepository extends JpaRepository<FeePayment, Integer>
{
}
