package com.mayorista.descuento.service;

import com.mayorista.descuento.model.Descuento;
import com.mayorista.descuento.repository.DescuentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DescuentoServiceTest {

    @Mock
    private DescuentoRepository repository;

    @InjectMocks
    private DescuentoService descuentoService;

    private Descuento descuentoFalso;

    @BeforeEach
    void setUp() {
        // preparamos el descuento de prueba
        descuentoFalso = new Descuento();
        descuentoFalso.setIdRegla(1L);
        descuentoFalso.setIdProducto(100L);
        descuentoFalso.setPorcentajeDescuento(15.0); // 15% de descuento
    }

    // prueba de creacion de descuento
    @Test
    void testCrearDescuento() {
        when(repository.save(any(Descuento.class))).thenReturn(descuentoFalso);

        Descuento resultado = descuentoService.crearDescuento(descuentoFalso);

        assertNotNull(resultado);
        assertEquals(100L, resultado.getIdProducto());
        assertEquals(15.0, resultado.getPorcentajeDescuento());
        verify(repository, times(1)).save(any(Descuento.class));
    }

    // prueba de busqueda por producto (exito)
    @Test
    void testObtenerDescuentoPorProducto_Exitoso() {
        // el metodo devuelve un Descuento directo (no un Optional)
        when(repository.findByIdProducto(100L)).thenReturn(descuentoFalso);

        Descuento resultado = descuentoService.obtenerDescuentoPorProducto(100L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getIdRegla());
        assertEquals(15.0, resultado.getPorcentajeDescuento());
        verify(repository, times(1)).findByIdProducto(100L);
    }

    // prueba de busqueda por producto (no encontrado)
    @Test
    void testObtenerDescuentoPorProducto_NoEncontrado() {
        // simulamos que la base de datos no tiene descuento para el producto 200
        when(repository.findByIdProducto(200L)).thenReturn(null);

        Descuento resultado = descuentoService.obtenerDescuentoPorProducto(200L);

        // comprobamos que el servicio devuelve nulo correctamente
        assertNull(resultado);
        verify(repository, times(1)).findByIdProducto(200L);
    }
}