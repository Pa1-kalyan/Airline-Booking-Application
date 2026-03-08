package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.CreateFlightRequest;
import com.pavan.PavanAirline.dtos.FlightDTO;
import com.pavan.PavanAirline.dtos.Response;
import com.pavan.PavanAirline.enums.City;
import com.pavan.PavanAirline.enums.Country;
import com.pavan.PavanAirline.enums.FlightStatus;

import java.time.LocalDate;
import java.util.List;

public interface FlightService {

    Response<?> createFlight(CreateFlightRequest createFlightRequest);
    Response<FlightDTO> getFlightById(Long id);
    Response<List<FlightDTO>> getAllFlights();
    Response<?> updateFlight(CreateFlightRequest createFlightRequest);
    Response<List<FlightDTO>> searchFlight(String departurePortIata, String arrivalPortIata, FlightStatus status, LocalDate departureDate);
    Response<List<City>> getAllCities();
    Response<List<Country>> getAllCountries();

}
