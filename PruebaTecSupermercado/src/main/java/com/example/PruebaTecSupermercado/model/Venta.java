package com.example.PruebaTecSupermercado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;

    @ManyToOne
    private Sucursal sucursal;

    @OneToMany(
            mappedBy = "venta",
            cascade = CascadeType.ALL,// modifica en cascada la modificacion/eliminacion
            orphanRemoval = true,// si tengo detalles de venta sin padre se eliminaran estos detalles
            fetch = FetchType.EAGER
    )
    private List<DetalleVenta> detalle = new ArrayList<>();
}
