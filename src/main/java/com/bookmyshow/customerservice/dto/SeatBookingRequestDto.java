package com.bookmyshow.customerservice.dto;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class SeatBookingRequestDto {
	
	@NotNull(message = "Show ID is required")
	@Positive(message = "Show ID must be positive")
    private int showId;
	
	@NotEmpty(message = "Please select at least one seat")
    private List<String> seatNumbers;
	
	@NotNull(message = "Customer ID is required")
	@Positive(message = "Customer ID must be positive")
    private int customerId;
	
	@Min(value = 6000000000L, message = "Phone number must start with 6, 7, 8, or 9")
    @Max(value = 9999999999L, message = "Phone number must contain exactly 10 digits")
    private String customerNumber;
	
	@NotBlank(message = "Customer name is required")
    private String customerName;

    public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }
}
