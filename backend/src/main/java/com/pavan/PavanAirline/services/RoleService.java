package com.pavan.PavanAirline.services;

import com.pavan.PavanAirline.dtos.Response;
import com.pavan.PavanAirline.dtos.RoleDTO;

import java.util.List;

public interface RoleService {
    Response<?> createRole(RoleDTO roleDTO);
    Response<?> updateRole(RoleDTO roleDTO);
    Response<List<RoleDTO>> getAllRoles();
}
