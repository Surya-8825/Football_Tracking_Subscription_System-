package com.examly.springapp.service;

import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

 private final PaymentRepository repository;

 public PaymentService(PaymentRepository repository) {
this.repository = repository;
 }

 public Payment save(Payment payment) { return repository.save(payment);
 }

 public List<Payment> getAll() {
 return repository.findAll();
 }
}
