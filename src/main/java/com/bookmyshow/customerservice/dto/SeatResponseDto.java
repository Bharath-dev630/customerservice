package com.bookmyshow.customerservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class SeatResponseDto {
	
	@NotNull(message = "Seat ID is required")
	@Positive(message = "Seat ID must be positive")
	private int id;
	
	@NotBlank(message = "Seat number is required")
	private String seatno;
	
	@NotBlank(message = "Seat category is required")
	private String category;
	
	@NotBlank(message = "Seat status is required")
	private String status;
	
	@NotNull(message = "Seat price is required")
	@PositiveOrZero(message = "Seat price cannot be negative")
	private int price;

	public SeatResponseDto(int id, String seatno, String category, String status, int price) {
		super();
		this.id = id;
		this.seatno = seatno;
		this.category = category;
		this.status = status;
		this.price = price;
	}

	public SeatResponseDto() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSeatno() {
		return seatno;
	}

	public void setSeatno(String seatno) {
		this.seatno = seatno;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
	
}
