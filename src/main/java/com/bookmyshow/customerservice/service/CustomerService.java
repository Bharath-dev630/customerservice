package com.bookmyshow.customerservice.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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
import com.bookmyshow.customerservice.exception.BookingsAreNotFoundException;
import com.bookmyshow.customerservice.exception.CustomerAlreadyExistWithPhoneException;
import com.bookmyshow.customerservice.exception.CustomerNotFoundWithIdException;
import com.bookmyshow.customerservice.exception.TicketNotFoundException;
import com.bookmyshow.customerservice.repository.CustomerRepository;
import com.bookmyshow.customerservice.repository.TicketRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerrepository;
	
	@Autowired
	private TicketRepository ticketrepository;
	
	@Autowired
	private RestTemplate restTemplate;
	
// 	============= Creating Customer Account ===============
	
	public ResponseEntity<ResponseStructure<Customer>> createAccount(CustomerDto c) {
		
		Optional<Customer> theatreoptional = customerrepository.findByPhone(c.getPhone());
		if(theatreoptional.isPresent()) {
			throw new CustomerAlreadyExistWithPhoneException();
		}
		Customer newcustomer = new Customer();
		newcustomer.setName(c.getName());
		newcustomer.setPhone(c.getPhone());
		newcustomer.setEmail(c.getEmail());
		newcustomer.setAge(c.getAge());
		newcustomer.setGender(c.getGender());
		
		Customer savedcustomer = customerrepository.save(newcustomer);
		ResponseStructure<Customer> rs = new ResponseStructure<Customer>();
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Customer created Successfully 👍");
		rs.setData(savedcustomer);
		
		return new ResponseEntity<ResponseStructure<Customer>>(rs,HttpStatus.CREATED);
	}

//	============= Customer Find by id Operation ===============
	

		public ResponseEntity<ResponseStructure<Customer>> findCustomer(long id) {
		
		    Customer customer = customerrepository.findById(id).orElseThrow(() -> new CustomerNotFoundWithIdException());
		
		    ResponseStructure<Customer> rs = new ResponseStructure<>();
		
		    rs.setStatuscode(HttpStatus.FOUND.value());
		    rs.setMessage("Customer Found Successfully");
		    rs.setData(customer);
		
		    return new ResponseEntity<>(rs, HttpStatus.FOUND);
		}


// 	=========== Customer Delete Operation ===============
	
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(long id) {
		
		Customer customer = customerrepository.findById(id).orElseThrow(() -> new CustomerNotFoundWithIdException());
		ResponseStructure<Customer> rs = new ResponseStructure<Customer>();
		customerrepository.delete(customer);
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Customer Deleted Successfully 👍");
		rs.setData(null);
		
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
//	============== Find All Movies ===============
	public MovieDto[] getAllMovies() {
		
		String url = "https://theatreservice-fx8a.onrender.com/admin/movie/allmovies";
		
		ResponseEntity<MovieDto[]> response = restTemplate.getForEntity(url, MovieDto[].class);
		MovieDto[] movies = response.getBody();
		
		ResponseStructure<MovieDto> rs = new ResponseStructure<MovieDto>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Movies Fetched Successfully..");
		return movies;
	}

//	============== Find Theatres matching with Movie Name and Language ===============
	
	public TheatreDto[] getTheatres(String movie, String language) {

	    String url = "https://theatreservice-fx8a.onrender.com/theatres/byMovie"+ "?movie=" + movie+ "&language=" + language;

	    ResponseEntity<TheatreDto[]> response = restTemplate.getForEntity(url, TheatreDto[].class);

	    return response.getBody();
	}
	
//	=============== Get All Available Seats ====================
	
//	public List<SeatResponseDto> getAllSeats(long showId) {
//		
//		String url = "http://localhost:8080/allAvailableSeats?showId="+showId;
//		
//		 ResponseEntity<ResponseStructure<List<SeatResponseDto>>> response =
//		            restTemplate.exchange(
//		                    url,
//		                    HttpMethod.GET,
//		                    null,
//		                    new ParameterizedTypeReference<ResponseStructure<List<SeatResponseDto>>>() {}
//		            );
//		return response.getBody().getData();
//		
//	}
	
	
	// Step 1:  Get seats from Theatre Service
	
    public List<SeatResponseDto> getSeats(long showId) {

        String url = "https://theatreservice-fx8a.onrender.com/theatre/seats/show?showId=" + showId;

        ResponseEntity<List<SeatResponseDto>> response =
        		
                restTemplate.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<SeatResponseDto>>() {});

        return response.getBody();
    }
    
    // Step 2: Select and lock seats
    public SeatLockResponse selectSeats(SeatBookingRequestDto request) {

        if (request.getSeatNumbers() == null || request.getSeatNumbers().isEmpty()) {

            throw new IllegalArgumentException("Please select at least one seat");
        }

        return lockSeats(request);
    }
// ============= Lock selected seats ===================
    
    public SeatLockResponse lockSeats(SeatBookingRequestDto request) {

        String url = "https://theatreservice-fx8a.onrender.com/theatre/seats/lock";

        HttpEntity<SeatBookingRequestDto> entity = new HttpEntity<>(request);

        ResponseEntity<SeatLockResponse> response = restTemplate.exchange(url,HttpMethod.POST,entity,SeatLockResponse.class);

        return response.getBody();

    }

    // Step 3: Make payment
    
    public TicketResponse makePayment(PaymentRequestDto request) {

         String url = "https://theatreservice-fx8a.onrender.com/theatre/seats/payment/confirm";
         HttpEntity<PaymentRequestDto> entity = new HttpEntity<>(request);
         ResponseEntity<TicketResponse> response = restTemplate.exchange(url,HttpMethod.POST,entity,TicketResponse.class);
         TicketResponse ticketResponse = response.getBody();
         
         System.out.println("Screen Number from Theatre Service: "+ ticketResponse.getScreenNumber());
         
         Ticket ticket = new Ticket();
         
         ticket.setBookingId(UUID.randomUUID().toString());
         ticket.setTicketId(ticketResponse.getTicketId());
         ticket.setMovieName(ticketResponse.getMovieName());
         ticket.setShowDate(ticketResponse.getShowDate());
         ticket.setShowTime(ticketResponse.getShowTime());
         ticket.setLanguage(ticketResponse.getLanguage());
         ticket.setScreenNumber(ticketResponse.getScreenNumber());
         ticket.setTheatreName(ticketResponse.getTheatreName());
         ticket.setSeatNumbers(String.join(", ", ticketResponse.getSeatNumbers()));
         ticket.setNumberOfSeats(ticketResponse.getNumberOfSeats());
         ticket.setTicketPrice(ticketResponse.getTicketPrice());
         ticket.setConvenienceFee(ticketResponse.getConvenienceFee());
         ticket.setTotalAmount(ticketResponse.getTotalAmount());
         ticket.setCustomerId(Integer.parseInt(ticketResponse.getCustomerId()));
         ticket.setCustomerNumber(ticketResponse.getCustomerNumber());
         ticket.setCustomerName(ticketResponse.getCustomerName());
         ticket.setShowId(ticketResponse.getShowId());
         ticket.setBookingDate(ticketResponse.getBookingDate());
         System.out.println("Screen Number before saving: "
        	        + ticket.getScreenNumber());
         ticketrepository.save(ticket);
         return ticketResponse;
    }

 // Retrieving all tickets/bookings of a customer

    public ResponseEntity<ResponseStructure<List<Ticket>>> history(int customerId) {

        List<Ticket> tickets = ticketrepository.findByCustomerId(customerId);
        if (tickets == null || tickets.isEmpty()) {
            throw new BookingsAreNotFoundException();
        }
        ResponseStructure<List<Ticket>> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Booking history fetched successfully");
        rs.setData(tickets);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
	
//  ----------------- Find booking/ticket using booking id --------------
    
    public ResponseEntity<ResponseStructure<Ticket>> findTicket(int ticketId) {

        Ticket ticket = ticketrepository.findById(ticketId).orElseThrow(() -> new TicketNotFoundException());

        ResponseStructure<Ticket> rs = new ResponseStructure<>();

        rs.setStatuscode(HttpStatus.OK.value());
        rs.setMessage("Ticket Found Successfully");
        rs.setData(ticket);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
//	---------------- Find Upcoming Movie -------------------
    
	public Object upcomingMovie() {

	    String url = "https://theatreservice-fx8a.onrender.com/theatre/upcomingMovies";
	    ResponseEntity<List<MovieDto>> response =restTemplate.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<MovieDto>>() {});
	    return response.getBody();
	}

	public String bookingStatus(long showId, String seatNumber) {

	    String url = "https://theatreservice-fx8a.onrender.com/theatre/bookingStatus/"+ showId + "/" + seatNumber;

	    return restTemplate.getForObject(url, String.class);
	}
}


//=========== Send payment request to Payment Service ================

//public PaymentResponse processPayment(PaymentRequestDto request) {
//
//  String url = "http://localhost:8082/payment/process";
//
//  HttpEntity<PaymentRequestDto> entity = new HttpEntity<>(request);
//
//  ResponseEntity<PaymentResponse> response = restTemplate.exchange(url,HttpMethod.POST,entity,PaymentResponse.class);
//
//  return response.getBody();
//}
