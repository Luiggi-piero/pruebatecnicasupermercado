package com.example.PruebaTecSupermercado.service;

import com.example.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.example.PruebaTecSupermercado.dto.VentaDTO;
import com.example.PruebaTecSupermercado.exception.NotFoundException;
import com.example.PruebaTecSupermercado.mapper.Mapper;
import com.example.PruebaTecSupermercado.model.DetalleVenta;
import com.example.PruebaTecSupermercado.model.Producto;
import com.example.PruebaTecSupermercado.model.Sucursal;
import com.example.PruebaTecSupermercado.model.Venta;
import com.example.PruebaTecSupermercado.repository.ProductoRepository;
import com.example.PruebaTecSupermercado.repository.SucursalRepository;
import com.example.PruebaTecSupermercado.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService implements IVentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;

    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepository.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();

        VentaDTO dto;
        for (Venta v : ventas) {
            dto = Mapper.toDTO(v);
            ventasDto.add(dto);
        }

        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDTO) {
        // validaciones
        if (ventaDTO == null) throw new RuntimeException("ventaDTO es null");
        if (ventaDTO.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDTO.getDetalle() == null || ventaDTO.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        // buscar la sucursal
        Sucursal sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal()).orElse(null);
        if (sucursal == null)
            throw new NotFoundException("Sucursal no encontrada");

        // Crear la venta
        Venta venta = new Venta();
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());
        venta.setSucursal(sucursal);
        venta.setTotal(ventaDTO.getTotal());

        // La lista de detalles
        // --> los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for (DetalleVentaDTO detDTO : ventaDTO.getDetalle()) {
            // Buscar producto
            Producto p = productoRepository.findByNombre(detDTO.getNombreProd()).orElse(null);

            if (p == null) {
                throw new NotFoundException("Producto no encontrado: " + detDTO.getNombreProd());
            }

            // Crear detalle
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProd(detDTO.getCantProd());
            detalleVent.setVenta(venta);

            detalles.add(detalleVent);
            totalCalculado = totalCalculado + (detDTO.getPrecio() * detDTO.getCantProd());
        }

        // Seteo de la lista de detalle venta
        venta.setDetalle(detalles);

        // Guardar en la bd
        venta = ventaRepository.save(venta);

        // Mapeo de salida
        VentaDTO ventaSalida = Mapper.toDTO(venta);

        return ventaSalida;
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        // Buscar si la venta existe
        Venta venta = ventaRepository.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrada");

        if (ventaDTO.getFecha() != null) {
            venta.setFecha(ventaDTO.getFecha());
        }

        if (ventaDTO.getEstado() != null) {
            venta.setEstado(ventaDTO.getEstado());
        }

        if (ventaDTO.getTotal() != null) {
            venta.setTotal(ventaDTO.getTotal());
        }

        if (ventaDTO.getIdSucursal() != null) {
            Sucursal sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal()).orElse(null);
            if (sucursal == null) throw new NotFoundException("Sucursal no encontrada");
            venta.setSucursal(sucursal);
        }

        ventaRepository.save(venta);

        VentaDTO ventaSalida = Mapper.toDTO(venta);
        return ventaSalida;
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta venta = ventaRepository.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrada");
        ventaRepository.deleteById(id);
    }
}
