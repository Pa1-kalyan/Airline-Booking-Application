package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.BookingDTO;
import com.pavan.PavanAirline.dtos.CreateBookingRequest;
import com.pavan.PavanAirline.dtos.Response;
import com.pavan.PavanAirline.enums.BookingStatus;

import java.util.List;

public interface BookingService {

    Response<?> createBooking(CreateBookingRequest createBookingRequest);
    Response<BookingDTO> getBookingById(Long id);
    Response<List<BookingDTO>> getAllBookings();
    Response<List<BookingDTO>> getMyBookings();
    Response<?> updateBookingStatus(Long id, BookingStatus status);
}
