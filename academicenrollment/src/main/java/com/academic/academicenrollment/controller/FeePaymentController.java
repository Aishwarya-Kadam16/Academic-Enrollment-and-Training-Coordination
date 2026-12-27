package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.FeePayment;
import com.academic.academicenrollment.service.FeePaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feepayment")
public class FeePaymentController
{
    private FeePaymentService feePaymentService;

    public FeePaymentController(FeePaymentService feePaymentService)
    {
        this.feePaymentService = feePaymentService;
    }

    @PostMapping("/post/{enrollmentId}")
    public ResponseEntity<FeePayment> createFeePayment(@RequestBody FeePayment feePayment,
                                                       @PathVariable Integer enrollmentId)
    {
        FeePayment feePayment1 = feePaymentService.createFeePayment(feePayment,enrollmentId);
        return ResponseEntity.status(HttpStatus.CREATED).body(feePayment1);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<FeePayment >> findAllPayment()
    {
        List<FeePayment > feePaymentList = feePaymentService.findAllPayment();
        return ResponseEntity.status(HttpStatus.OK).body(feePaymentList);
    }

    @GetMapping("/get/{paymentId}")
    public ResponseEntity<FeePayment> findPaymentById(@PathVariable Integer paymentId)
    {
        FeePayment feePayment = feePaymentService.findPaymentById(paymentId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(feePayment);
    }

    @DeleteMapping("/delete/{paymentId}")
    public ResponseEntity<Void > deletePayment(@PathVariable Integer paymentId)
    {
        feePaymentService.deletePayment(paymentId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{paymentId}")
    public ResponseEntity<FeePayment> updatePayment(@RequestBody FeePayment feePayment ,
                                                    @PathVariable Integer paymentId)
    {
        FeePayment feePayment1 = feePaymentService.updatePayment(feePayment,paymentId);
        return ResponseEntity.status(HttpStatus.OK).body(feePayment1);
    }

    @PatchMapping("/patch/{paymentId}")
    public ResponseEntity<FeePayment> patchPayment(@RequestBody FeePayment feePayment ,
                                                    @PathVariable Integer paymentId)
    {
        FeePayment feePayment1 = feePaymentService.patchFeePayment(feePayment,paymentId);
        return ResponseEntity.status(HttpStatus.OK).body(feePayment1);
    }
}
