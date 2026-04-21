package com.santhosh.studentapi;

import jakarta.validation.constraints.NotBlank;

public class StudentUpdateRequest {
    @NotBlank(message = "Name cannot be blank")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
