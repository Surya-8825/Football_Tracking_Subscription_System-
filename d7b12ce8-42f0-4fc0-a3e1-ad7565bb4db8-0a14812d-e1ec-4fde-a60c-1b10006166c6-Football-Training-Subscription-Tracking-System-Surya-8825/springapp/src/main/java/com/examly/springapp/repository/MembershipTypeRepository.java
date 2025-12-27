package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.MembershipType;
import java.util.List;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {

    List<MembershipType> findByTypeName(String typeName);

    List<MembershipType> findByPriceBetween(double min, double max);

    List<MembershipType> findByDurationInMonthsGreaterThan(int duration);

    List<MembershipType> findByPriceLessThan(double price);
}
