package com.bookmyshow.customerservice.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.customerservice.dto.TicketResponse;
import com.bookmyshow.customerservice.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    boolean existsByBookingId(String bookingId);

    Optional<Ticket> findByBookingId(String bookingId);

//	public Optional<Ticket> findById(int customerId);

	List<Ticket> findByCustomerId(int customerId);

	void save(TicketResponse ticketResponse);
}
