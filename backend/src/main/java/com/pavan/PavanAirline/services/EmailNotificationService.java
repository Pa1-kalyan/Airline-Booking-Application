package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.entities.Booking;
import com.pavan.PavanAirline.entities.User;

public interface EmailNotificationService {

    void sendBookingTickerEmail(Booking booking);
    void sendWelcomeEmail(User user);

}
