package com.example.spring03.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data // 包含Getter,Setter,ToString
public class User {
    private int id;
    private String name;
    private boolean gender;
}
