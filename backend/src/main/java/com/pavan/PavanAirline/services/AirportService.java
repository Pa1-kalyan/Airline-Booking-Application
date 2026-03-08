package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.AirportDTO;
import com.pavan.PavanAirline.dtos.Response;

import java.util.List;

public interface AirportService {

    Response<?> createAirport(AirportDTO airportDTO);

    Response<?> updateAirport(AirportDTO airportDTO);

    Response<List<AirportDTO>> getAllAirports();

    Response<AirportDTO> getAirportById(Long id);

}
