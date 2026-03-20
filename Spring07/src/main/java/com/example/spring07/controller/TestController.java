package com.example.spring07.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring07.util.JwtToken;

@RequestMapping("/test")
@RestController
public class TestController {

    @RequestMapping("/test1")
    public void test1() {
        String token = JwtToken.creatToken("2:brad2@brad.tw");
        System.out.println(token);
    }

    @RequestMapping("/test2/{token}")
    public void test2(@PathVariable String token) {
        String subject = JwtToken.parseToken(token);
        System.out.println(subject);
    }

}
