package com.bookmyshow.customerservice.dto;

public class PaymentResponse {

//    private String bookingId;
    private String paymentStatus;
    private String message;
//    private BookingConfirmationResponse bookingDetails;

//    public String getBookingId() {
//        return bookingId;
//    }
//
//    public void setBookingId(String bookingId) {
//        this.bookingId = bookingId;
//    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

//    public BookingConfirmationResponse getBookingDetails() {
//        return bookingDetails;
//    }
//
//    public void setBookingDetails(
//            BookingConfirmationResponse bookingDetails) {
//        this.bookingDetails = bookingDetails;
//    }
}
