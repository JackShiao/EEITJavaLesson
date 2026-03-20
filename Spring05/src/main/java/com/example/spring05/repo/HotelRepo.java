package com.example.spring05.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring05.entity.Hotel;

public interface HotelRepo extends JpaRepository<Hotel, Long>{

}
