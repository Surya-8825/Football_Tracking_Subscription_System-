package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipTypeService {

    private final MembershipTypeRepository repository;

    public MembershipTypeService(MembershipTypeRepository repository) {
        this.repository = repository;
    }

    public MembershipType save(MembershipType membershipType) {
        return repository.save(membershipType);
    }

    public MembershipType update(Long id, MembershipType membershipType) {
        MembershipType existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTypeName(membershipType.getTypeName());
            existing.setPrice(membershipType.getPrice());
            existing.setDurationInMonths(membershipType.getDurationInMonths());
            return repository.save(existing);
        }
        return null;
    }

    public List<MembershipType> getAll() {
        return repository.findAll();
    }

    public MembershipType getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<MembershipType> getByName(String name) {
        return repository.findByTypeName(name);
    }

    public List<MembershipType> getByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    public List<MembershipType> getByPriceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }

    public List<MembershipType> getByDurationGreaterThan(int duration) {
        return repository.findByDurationInMonthsGreaterThan(duration);
    }
}
