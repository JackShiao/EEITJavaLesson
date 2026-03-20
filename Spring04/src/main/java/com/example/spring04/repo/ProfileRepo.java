package com.example.spring04.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring04.entity.Profile;

public interface ProfileRepo extends JpaRepository<Profile, Long>{
    
}
