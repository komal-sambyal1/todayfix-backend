package com.todayfix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todayfix.entity.Business;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    List<Business> findByCategoryAndCity(String category, String city);
    List<Business> findByCity(String city);

}