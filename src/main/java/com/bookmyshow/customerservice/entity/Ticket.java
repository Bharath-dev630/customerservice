package com.bookmyshow.customerservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    
    @NotNull(message = "Ticket ID is required")
    @Positive(message = "Ticket ID must be positive")
    private Long ticketId;
    
    @NotBlank(message = "Booking ID is required")
    private String bookingId;
    
    @NotBlank(message = "Movie name is required")
    private String movieName;
    
    @NotNull(message = "Show date is required")
    private LocalDate showDate;
    
    @NotNull(message = "Show time is required")
    private LocalTime showTime;
    
    @NotBlank(message = "Language is required")
    private String language;
    
    @Positive(message = "Number of seats must be positive")
    private int numberOfSeats;

    @NotBlank(message = "Seat numbers are required")
    private String seatNumbers;
    
    @NotBlank(message = "Theatre name is required")
    private String theatreName;
    
    @PositiveOrZero(message = "Ticket price cannot be negative")
    private double ticketPrice;
    
    @PositiveOrZero(message = "Convenience fee cannot be negative")
    private double convenienceFee;
    
    @PositiveOrZero(message = "Total amount cannot be negative")
    private double totalAmount;
    
    @Positive(message = "Screen number must be positive")
    private int screenNumber;
    
    @NotBlank(message = "Customer name is required")
    private String customerName;
    
    @Positive(message = "Customer ID must be positive")
    private int customerId;
    
    @Positive(message = "Customer number must be positive")
    private long customerNumber;
    
    @Positive(message = "Show ID must be positive")
	private int showId;
    
    @NotNull(message = "Booking date is required")
    private LocalDateTime bookingDate;
    
    public Ticket() {
    	
    }
    
    
    // Getters and setters
    
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Long getTicketId() {
		return ticketId;
	}

	public void setTicketId(Long ticketId) {
		this.ticketId = ticketId;
	}

	public String getBookingId() {
		return bookingId;
	}

	public long getCustomerNumber() {
		return customerNumber;
	}
	
	public void setCustomerNumber(long customerNumber) {
		this.customerNumber = customerNumber;
	}
	
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public LocalDate getShowDate() {
		return showDate;
	}

	public void setShowDate(LocalDate showDate) {
		this.showDate = showDate;
	}

	public LocalTime getShowTime() {
		return showTime;
	}

	public void setShowTime(LocalTime showTime) {
		this.showTime = showTime;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public int getNumberOfSeats() {
		return numberOfSeats;
	}

	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}

	public String getSeatNumbers() {
		return seatNumbers;
	}

	public void setSeatNumbers(String seatNumbers) {
		this.seatNumbers = seatNumbers;
	}

	public String getTheatreName() {
		return theatreName;
	}

	public void setTheatreName(String theatreName) {
		this.theatreName = theatreName;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public double getConvenienceFee() {
		return convenienceFee;
	}

	public void setConvenienceFee(double convenienceFee) {
		this.convenienceFee = convenienceFee;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getScreenNumber() {
		return screenNumber;
	}

	public void setScreenNumber(int screenNumber) {
		this.screenNumber = screenNumber;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getShowId() {
		return showId;
	}

	public void setShowId(int showId) {
		this.showId = showId;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
    
}
