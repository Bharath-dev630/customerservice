package com.bookmyshow.customerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TheatreDto {

	@NotBlank(message = "Theatre name is required")
	private String name;
	
	@NotBlank(message = "Theatre description is required")
    private String description;
	
	@NotBlank(message = "City is required")
    private String city;
	
	@Min(value = 6000000000L, message = "Phone number must start with 6, 7, 8, or 9")
    @Max(value = 9999999999L, message = "Phone number must contain exactly 10 digits")
    private long contactnumber;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Please enter a valid email")
    private String email;
	
	@NotNull(message = "Total screens is required")
	@Positive(message = "Total screens must be greater than zero")
    private int totalscreens;

	public TheatreDto() {
		super();
	}

	public TheatreDto(String name, String description, String city, long contactnumber, String email,
			int totalscreens) {
		super();
		this.name = name;
		this.description = description;
		this.city = city;
		this.contactnumber = contactnumber;
		this.email = email;
		this.totalscreens = totalscreens;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public long getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(long contactnumber) {
		this.contactnumber = contactnumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getTotalscreens() {
		return totalscreens;
	}

	public void setTotalscreens(int totalscreens) {
		this.totalscreens = totalscreens;
	}
    
    
    
}
