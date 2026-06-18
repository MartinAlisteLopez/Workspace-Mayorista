package com.mayorista.logistica.service;

import com.mayorista.logistica.model.Despacho;
import com.mayorista.logistica.repository.DespachoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DespachoServiceTest {

    @Mock
    private DespachoRepository despachoRepository;

    @InjectMocks
    private DespachoService despachoService;

    private Despacho despachoFalso;

    @BeforeEach
    void setUp() {
        // preparamos el despacho de prueba
        despachoFalso = new Despacho();
        despachoFalso.setIdDespacho(1L);
        despachoFalso.setIdPedido(100L);
        despachoFalso.setEstadoDespacho("Preparando el pedido");
        despachoFalso.setFechaEntrega(LocalDateTime.now().plusDays(2));
    }

    // prueba de creacion de despacho
    @Test
    void testCrearDespacho() {
        // cuando guarde cualquier despacho, devuelve el falso que armamos arriba
        when(despachoRepository.save(any(Despacho.class))).thenReturn(despachoFalso);

        Despacho resultado = despachoService.crearDespacho(100L);

        assertNotNull(resultado);
        assertEquals(100L, resultado.getIdPedido());
        assertEquals("Preparando el pedido", resultado.getEstadoDespacho());
        assertNotNull(resultado.getFechaEntrega());
        verify(despachoRepository, times(1)).save(any(Despacho.class));
    }

    // prueba de busqueda por id (exito)
    @Test
    void testObtenerDespachoPorId_Exitoso() {
        when(despachoRepository.findById(1L)).thenReturn(Optional.of(despachoFalso));

        Despacho resultado = despachoService.obtenerDespachoPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getIdDespacho());
        assertEquals(100L, resultado.getIdPedido());
        verify(despachoRepository, times(1)).findById(1L);
    }

    // prueba de busqueda por id (no encontrado)
    @Test
    void testObtenerDespachoPorId_NoEncontrado() {
        // simulamos que la base de datos devuelve un vacio
        when(despachoRepository.findById(2L)).thenReturn(Optional.empty());

        Despacho resultado = despachoService.obtenerDespachoPorId(2L);

        // service devuelve null si no encuentra el despacho, asi que verificamos eso
        assertNull(resultado);
        verify(despachoRepository, times(1)).findById(2L);
    }
}