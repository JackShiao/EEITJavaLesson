package com.example.spring03.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring03.entity.Member;

public interface MemberRespository extends JpaRepository<Member, Long>{
    boolean existsByEmail(String email);
    Optional<Member> findByEmail(String email);
}
