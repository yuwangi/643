package com.example.checkin.dto;

import javax.validation.constraints.NotBlank;

public class CheckInRequest {

    @NotBlank(message = "Check-in code cannot be empty")
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
