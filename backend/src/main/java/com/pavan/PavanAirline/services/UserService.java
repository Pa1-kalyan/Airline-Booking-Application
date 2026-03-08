package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.Response;
import com.pavan.PavanAirline.dtos.UserDTO;
import com.pavan.PavanAirline.entities.User;

import java.util.List;

public interface UserService {

    User currentUser();

    Response<?> updateMyAccount(UserDTO userDTO);

    Response<List<UserDTO>> getAllPilots();

    Response<UserDTO> getAccountDetails();
}
