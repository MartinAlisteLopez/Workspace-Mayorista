package com.mayorista.descuento.controller;

import com.mayorista.descuento.model.Descuento;
import com.mayorista.descuento.service.DescuentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/descuentos")
public class DescuentoController {

    @Autowired
    private DescuentoService descuentoService;

    @PostMapping("/crear")
    public ResponseEntity<Descuento> crearDescuento(@RequestBody Descuento descuento) {
        Descuento nuevoDescuento = descuentoService.crearDescuento(descuento);
        return new ResponseEntity<>(nuevoDescuento, HttpStatus.CREATED);
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<Descuento> validarDescuentoProducto(@PathVariable Long idProducto) {
        Descuento descuento = descuentoService.obtenerDescuentoPorProducto(idProducto);

        if (descuento != null) {
            return new ResponseEntity<>(descuento, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}