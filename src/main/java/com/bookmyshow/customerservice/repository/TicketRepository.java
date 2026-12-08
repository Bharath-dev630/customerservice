package com.bookmyshow.customerservice.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookmyshow.customerservice.entity.Customer;
import com.bookmyshow.customerservice.entity.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    boolean existsByBookingId(String bookingId);

    Optional<Ticket> findByBookingId(String bookingId);

    List<Ticket> findByCustomerId(int customerId);

}
