package com.example.spring03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring03.entity.Member;
import com.example.spring03.repository.MemberRespository;
import com.example.spring03.util.BCrypt;

@Service
public class MemberService {
    @Autowired
    private MemberRespository respository;    

    public boolean checkEmail(String email) {
        return respository.existsByEmail(email);
    } 

    public boolean register(Member member) {
        if (respository.existsByEmail(member.getEmail())) {
            return false;
        }

        member.setPasswd(BCrypt.hashpw(member.getPasswd(), BCrypt.gensalt()));
        Member m = respository.save(member);
        System.out.println(m.getId());
        return m != null;

    }
}
