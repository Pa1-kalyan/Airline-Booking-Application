package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.LoginRequest;
import com.pavan.PavanAirline.dtos.LoginResponse;
import com.pavan.PavanAirline.dtos.RegistrationRequest;
import com.pavan.PavanAirline.dtos.Response;

public interface AuthService {

    Response<?> register(RegistrationRequest registrationRequest);
    Response<LoginResponse> login(LoginRequest loginRequest);
}
