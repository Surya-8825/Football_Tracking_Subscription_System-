package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipService {
 private final MembershipRepository repository;

public MembershipService(MembershipRepository repository) {
 this.repository = repository;
 }

 public Membership save(Membership membership) {
 return repository.save(membership);
}

 public List<Membership> getAll() {
 return repository.findAll();
 }

 public Membership getById(Long id) {
 return repository.findById(id).orElse(null);
 }
}
