package com.example.spring08.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring08.dto.Login;
import com.example.spring08.entity.Member;
import com.example.spring08.repo.MemberRepo;
import com.example.spring08.response.LoginResponse;
import com.example.spring08.util.BCrypt;
import com.example.spring08.util.JwtToken;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/auth")
@RestController
public class AuthController {

    @Autowired
    private MemberRepo memberRepo;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login) {
        Member member = memberRepo.findByEmail(login.getEmail()).orElse(null);
        if (member == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("帳號錯誤");            
        }
        if (!BCrypt.checkpw(login.getPasswd(), member.getPasswd())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("密碼錯誤");            
            
        }
        String token = JwtToken.creatToken(member.getEmail());

        return ResponseEntity.ok(new LoginResponse(token, member.getEmail(), member.getName()));
    }
    
}
