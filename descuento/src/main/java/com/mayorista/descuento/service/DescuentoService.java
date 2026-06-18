package com.mayorista.descuento.service;

import com.mayorista.descuento.model.Descuento;
import com.mayorista.descuento.repository.DescuentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DescuentoService {

    @Autowired
    private DescuentoRepository repository;

    // agrega nueva regla al para los decuentos
    public Descuento crearDescuento(Descuento descuento) {
        return repository.save(descuento);
    }
    public Descuento obtenerDescuentoPorProducto(Long idProducto) {
        return repository.findByIdProducto(idProducto);
    }
}