package com.bookmyshow.customerservice.controller;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bookmyshow.customerservice.dto.CustomerDto;
import com.bookmyshow.customerservice.dto.MovieDto;
import com.bookmyshow.customerservice.dto.PaymentRequestDto;
import com.bookmyshow.customerservice.dto.ResponseStructure;
import com.bookmyshow.customerservice.dto.SeatBookingRequestDto;
import com.bookmyshow.customerservice.dto.SeatLockResponse;
import com.bookmyshow.customerservice.dto.SeatResponseDto;
import com.bookmyshow.customerservice.dto.TheatreDto;
import com.bookmyshow.customerservice.dto.TicketResponse;
import com.bookmyshow.customerservice.entity.Customer;
import com.bookmyshow.customerservice.entity.Ticket;
import com.bookmyshow.customerservice.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService customerservice;
	
	@PostMapping("/customer/createAccount")
	public ResponseEntity<ResponseStructure<Customer>> createAccount(@RequestBody @Valid CustomerDto customerdto) {
			
		return customerservice.createAccount(customerdto);	
	}
	
	@GetMapping("/customer/findCustomer")
	public ResponseEntity<ResponseStructure<Customer>> findCustomer(@RequestParam long id) {
			
		return customerservice.findCustomer(id);
	}
	
	@DeleteMapping("/customer/deleteCustomer")
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(@RequestParam long id) {
		
		return customerservice.deleteCustomer(id);
	}
	
	@GetMapping("/customer/allmovies")
	public MovieDto[] allMovies(){
		
		return customerservice.getAllMovies();
	}
	
	@GetMapping("/customer/findmovies")
	public TheatreDto[] findTheatres(@RequestParam String movie, @RequestParam String language) {
		
		return customerservice.getTheatres(movie,language);
	}
	
    @GetMapping("/seats")
    public ResponseEntity<List<SeatResponseDto>> getSeats(@RequestParam long showId) {

        return ResponseEntity.ok(customerservice.getSeats(showId));
    }

    // Select and lock seats
    @PostMapping("/customer/select-seats")
    public ResponseEntity<SeatLockResponse> selectSeats(@Valid @RequestBody SeatBookingRequestDto request) {

        return ResponseEntity.ok(customerservice.selectSeats(request));
    }

    // Make payment
    @PostMapping("/customer/pay")
    public ResponseEntity<@Nullable TicketResponse> makePayment(@Valid @RequestBody PaymentRequestDto request) {

        return ResponseEntity.ok(customerservice.makePayment(request));
    }
	
    // Retrieve all tickets/bookings of a customer
    
    @GetMapping("/customer/ticketPurchase/history")
    public ResponseEntity<ResponseStructure<List<Ticket>>> history(@RequestParam int customerId) {
    	
    	return customerservice.history(customerId);
    }
	
    // Find booking/ticket using booking id
 	@GetMapping("/customer/ticketPurchase/find")
 	public ResponseEntity<ResponseStructure<Ticket>> findTicket(@RequestParam long ticketId) {
 		
 		return customerservice.findTicket(ticketId);
 	}
 	
 	// Get upcoming movie bookings
 	@GetMapping("/customer/ticketPurchase/upcomingMovies")
 	public Object upcomingMovie() {
 		
 		return customerservice.upcomingMovie();
 	}
 	
 	// Check booking status
 	@GetMapping("/customer/bookingStatus")
 	public Object bookingStatus(@RequestParam long showId,@RequestParam String seatNumber) {

 	    return customerservice.bookingStatus(showId, seatNumber);
 	} 
 	
	
}
