package com.example.spring03.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring03.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long>{
    
}
