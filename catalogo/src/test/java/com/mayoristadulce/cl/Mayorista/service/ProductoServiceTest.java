package com.mayoristadulce.cl.Mayorista.service;

import com.mayoristadulce.cl.Mayorista.model.Producto;
import com.mayoristadulce.cl.Mayorista.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoFalso;

    @BeforeEach
    void setUp() {
        // producto de prueba usando los campos exactos de tu modelo
        productoFalso = new Producto();
        productoFalso.setIdProducto(1L);
        productoFalso.setCodigoSku("SKU-DUL-001");
        productoFalso.setNombre("Caja Alfajores x24");
        productoFalso.setMarca("Lagos del Sur");
        productoFalso.setPrecioMayorista(8500);
    }

//prueba de listar a todos
    @Test
    void testListarTodos() {
        when(productoRepository.findAll()).thenReturn(Arrays.asList(productoFalso));

        List<Producto> resultado = productoService.listarTodos();

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        assertEquals("Caja Alfajores x24", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

//prueba de guardado
    @Test
    void testGuardar() {
        when(productoRepository.save(any(Producto.class))).thenReturn(productoFalso);

        Producto resultado = productoService.guardar(productoFalso);

        assertNotNull(resultado);
        assertEquals("SKU-DUL-001", resultado.getCodigoSku());
        assertEquals(8500, resultado.getPrecioMayorista());
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

//prueba de busqueda por id
    @Test
    void testBuscarPorId() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoFalso));

        Optional<Producto> resultado = productoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getIdProducto());
        verify(productoRepository, times(1)).findById(1L);
    }

//prueba de eleccion (exito)
    @Test
    void testEliminar_Exitoso() {
        when(productoRepository.existsById(1L)).thenReturn(true);
        // deleteById no retorna nada no necesitamos hacer when

        boolean resultado = productoService.eliminar(1L);

        assertTrue(resultado);
        verify(productoRepository, times(1)).existsById(1L);
        verify(productoRepository, times(1)).deleteById(1L);
    }

    //prueba de eliminacion (fallo)
    @Test
    void testEliminar_NoEncontrado() {
        when(productoRepository.existsById(2L)).thenReturn(false);

        boolean resultado = productoService.eliminar(2L);

        assertFalse(resultado);
        verify(productoRepository, times(1)).existsById(2L);
        verify(productoRepository, never()).deleteById(anyLong());
    }

//prueba de fallo de descuento caido
    @Test
    void testObtenerProductoConDescuento_ManejoDeError() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoFalso));

        //esto en la prueba el WebClient intentará llamar al puerto 8089
        // cmo no hay un servidor real corriendo ahí durante la prueba, fallara y
        // entrará a el bloque "catch" devolviendo el producto con su precio original
        Producto resultado = productoService.obtenerProductoConDescuento(1L);

        assertNotNull(resultado);
        assertEquals(8500, resultado.getPrecioMayorista());
        verify(productoRepository, times(1)).findById(1L);
    }
}