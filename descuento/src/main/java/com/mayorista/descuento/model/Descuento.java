package com.mayorista.descuento.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "descuentos")
public class Descuento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_regla")
    private Long idRegla;
    @Column(name = "id_producto")
    private Long idProducto;
    @Column(name = "porcentaje_descuento")
    private Double porcentajeDescuento;
}