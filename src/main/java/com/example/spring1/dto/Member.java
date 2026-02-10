package com.example.spring1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Negative;
import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class Member {
    private Integer id;

    @Email
    private String email;

    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{6,}$")
    private String passwd;

   /* 
    @Min(3)              // 數值型欄位：最小值為3（如年齡、分數等，對字串無效）
    @Max(20)             // 數值型欄位：最大值為20（同上，對字串無效）
    @NotBlank            // 字串欄位：不可為null、不可全空白（常用於表單必填）
    @Positive            // 數值型欄位：必須是正數（>0）
    @PositiveOrZero      // 數值型欄位：必須是正數或0（>=0）
    @Negative            // 數值型欄位：必須是負數（<0）
    @NegativeOrZero      // 數值型欄位：必須是負數或0（<=0）
    @Past                // 日期型欄位：必須是過去的日期
    @FutureOrPresent     // 日期型欄位：必須是現在或未來的日期
    */
    @Size(min = 3, max = 20) // 字串欄位：長度必須介於3~20之間（含3和20）
    private String name;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}
