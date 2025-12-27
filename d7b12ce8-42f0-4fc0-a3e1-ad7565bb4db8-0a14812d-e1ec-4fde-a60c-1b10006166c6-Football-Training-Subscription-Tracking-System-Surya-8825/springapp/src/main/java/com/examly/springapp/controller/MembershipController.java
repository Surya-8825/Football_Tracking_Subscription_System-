package com.examly.springapp.controller;

import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memberships")
public class MembershipController {

    private final MembershipService service;

    public MembershipController(MembershipService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Membership> create(@RequestBody Membership membership) {
        return new ResponseEntity<>(service.save(membership), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Membership>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membership> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}
