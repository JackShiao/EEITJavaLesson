package com.example.spring03.service;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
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

    public boolean login(String email, String passwd) {
        Member member = respository.findByEmail(email).orElse(null);
        if (member != null && BCrypt.checkpw(passwd, member.getPasswd())) {
            return true;         
        }
        return false;
    }
    
    public boolean loginV2(String email, String passwd) {
        Member member = new Member();
        member.setEmail(email);
        Example<Member> ex = Example.of(member);
        if (respository.exists(ex)) {
            List<Member> members = respository.findAll(ex);
            Member dbMember = members.get(0);
            if (BCrypt.checkpw(passwd, dbMember.getPasswd())) {
                return true;
            }
        }
        return false;
    }

    public Member loginV3(String email, String passwd) {
        Member member = respository.findByEmail(email).orElse(null);
        if (member != null && BCrypt.checkpw(passwd, member.getPasswd())) {
            return member;         
        }
        return null;
    }
    
}
