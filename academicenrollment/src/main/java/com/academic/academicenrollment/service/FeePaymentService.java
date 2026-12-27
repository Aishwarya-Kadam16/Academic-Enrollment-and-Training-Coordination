package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Enrollment;
import com.academic.academicenrollment.entity.FeePayment;
import com.academic.academicenrollment.repository.EnrollmentRepository;
import com.academic.academicenrollment.repository.FeePaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeePaymentService
{
    private FeePaymentRepository feePaymentRepository;
    private EnrollmentRepository enrollmentRepository;

    public FeePaymentService(FeePaymentRepository feePaymentRepository,
                             EnrollmentRepository enrollmentRepository)
    {
        this.feePaymentRepository = feePaymentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public FeePayment createFeePayment(FeePayment feePayment, Integer enrollmentId)
    {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow();
        feePayment.setEnrollment(enrollment);
        return feePaymentRepository.save(feePayment);
    }

    public List<FeePayment> findAllPayment()
    {
        return feePaymentRepository.findAll();
    }

    public Optional<FeePayment> findPaymentById(Integer paymentId)
    {
        Optional<FeePayment> feePayment = feePaymentRepository.findById(paymentId);
        return feePayment;
    }

    public void deletePayment(Integer paymentId)
    {
        feePaymentRepository.deleteById(paymentId);
    }

    public FeePayment updatePayment(FeePayment feePayment,
                                                    Integer paymentId)
    {
        Optional<FeePayment> optionalFeePayment = feePaymentRepository.findById(paymentId);

        FeePayment existingPayment = optionalFeePayment.orElseThrow();

        existingPayment.setPaymentDate(feePayment.getPaymentDate());
        existingPayment.setAmountPaid(feePayment.getAmountPaid());

        return feePaymentRepository.save(existingPayment);
    }

    public FeePayment patchFeePayment(FeePayment feePayment,
                                                   Integer paymentId)
    {
        Optional<FeePayment> optionalFeePayment = feePaymentRepository.findById(paymentId);

        FeePayment existingPayment = optionalFeePayment.orElseThrow();

        if(feePayment.getPaymentDate() != null)
        {
            existingPayment.setPaymentDate(feePayment.getPaymentDate());
        }

        if(feePayment.getAmountPaid() != null)
        {
            existingPayment.setAmountPaid(feePayment.getAmountPaid());
        }

        return feePaymentRepository.save(existingPayment);
    }
}
