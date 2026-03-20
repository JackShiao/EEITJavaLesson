package com.example.spring07.exception;

public class JwtAuthException extends RuntimeException{
    public JwtAuthException(String mesg) {
        super(mesg);
    }
}
