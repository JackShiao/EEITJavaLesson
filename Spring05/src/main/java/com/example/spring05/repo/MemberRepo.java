package com.example.spring05.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring05.entity.Member;

public interface MemberRepo extends JpaRepository<Member, Long>{
    Member findByEmail(String email);
}
