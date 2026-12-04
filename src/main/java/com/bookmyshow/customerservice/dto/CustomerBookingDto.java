package com.bookmyshow.customerservice.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CustomerBookingDto {

	@NotBlank(message = "Customer ID is required")
    private String customerId;
	
	@NotNull(message = "Customer number is required")
	@Positive(message = "Customer number must be positive")
    private long customerNumber;
	
	@NotBlank(message = "Customer name is required")
    private String customerName;
	
	@NotNull(message = "Show ID is required")
	@Positive(message = "Show ID must be positive")
    private int showId;
	
	@NotEmpty(message = "Please select at least one seat")
    private List<String> seatNumbers;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public long getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(long customerNumber) {
        this.customerNumber = customerNumber;
    }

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
}
