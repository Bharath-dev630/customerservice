package com.bookmyshow.customerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CustomerDto {
	
	@NotBlank(message = "Name is required")
    private String name;
	
    @Email(message = "Please enter a valid email")
    private String email;
    
    @Min(value = 6000000000L, message = "Phone number must start with 6, 7, 8, or 9")
    @Max(value = 9999999999L, message = "Phone number must contain exactly 10 digits")
    private long phone;
    
    @Min(value=10, message = "Age must be at least 10")
    @Max(value=50, message = "Age must not exceed 50")
    private int age;
    
    @NotBlank(message = "Gender is required")
    private String gender;

    // Default Constructor
    public CustomerDto() {

    }

    // Parameterized Constructor
    public CustomerDto(String name, String email, long phone, int age, String gender) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.gender = gender;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}