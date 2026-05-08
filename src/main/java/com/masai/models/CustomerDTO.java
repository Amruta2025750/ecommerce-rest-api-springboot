package com.masai.models;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CustomerDTO {

    // 🔥 Map JSON "mobileNo" → Java "mobileId"
    @NotNull(message = "Mobile number cannot be null")
    @JsonProperty("mobileNo")
    @Pattern(regexp = "[6789][0-9]{9}", message = "Enter valid 10 digit mobile number")
    private String mobileId;

    @NotNull(message = "Please enter the password")
    @Pattern(
        regexp = "[A-Za-z0-9!@#$%^&*_]{8,15}",
        message = "Password must be 8-15 characters"
    )
    private String password;

    @Email(message = "Enter valid email")
    private String emailId;

    // ✅ Default constructor (VERY IMPORTANT)
    public CustomerDTO() {}

    // ✅ Getters & Setters

    public String getMobileId() {
        return mobileId;
    }

    public void setMobileId(String mobileId) {
        this.mobileId = mobileId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
}