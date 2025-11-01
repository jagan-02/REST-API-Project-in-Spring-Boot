package com.api.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


//It is the DTO class of the employee entity
public class EmployeeDto {

    private Long id;

    @NotBlank
    @Size(min = 2, message = "At least give 2 characters")
    private String name;

    @Email
    private String email;

    @Size(min = 10, max = 10, message = "Invalid Mobile Number")
    private String mobile;

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
