package com.example.PruebaTecSupermercado.service;

import com.example.PruebaTecSupermercado.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {
    List<SucursalDTO> traerSucursales();

    SucursalDTO crearSucursal(SucursalDTO sucursalDto);

    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO);

    void eliminarSucursal(Long id);
}
