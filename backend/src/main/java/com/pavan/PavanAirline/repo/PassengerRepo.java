package com.pavan.PavanAirline.repo;

import com.pavan.PavanAirline.entities.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepo extends JpaRepository<Passenger, Long> {
}
