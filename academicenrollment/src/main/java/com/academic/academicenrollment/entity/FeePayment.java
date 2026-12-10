package com.academic.academicenrollment.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "feePayment")
public class FeePayment
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer paymentId;
    private LocalDate paymentDate;
    private Long amountPaid;

    @ManyToOne
    @JoinColumn(name = "enrollmentId")
    private Enrollment enrollment;

}
