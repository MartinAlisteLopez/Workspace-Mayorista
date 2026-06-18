package com.mayorista.descuento.repository;

import com.mayorista.descuento.model.Descuento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DescuentoRepository extends JpaRepository<Descuento, Long> {
    Descuento findByIdProducto(Long idProducto);
}