package com.mayoristadulce.cl.Mayorista.service;

import com.mayoristadulce.cl.Mayorista.dto.DescuentoDTO;
import com.mayoristadulce.cl.Mayorista.model.Producto;
import com.mayoristadulce.cl.Mayorista.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("http://localhost:8089/api/v1/descuentos")
            .build();

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public boolean eliminar(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Producto obtenerProductoConDescuento(Long idProducto) {
        Optional<Producto> productoOpt = productoRepository.findById(idProducto);

        if (productoOpt.isEmpty()) {
            throw new RuntimeException("El producto no encontro en el catálogo");
        }

        Producto producto = productoOpt.get();

        try {
            DescuentoDTO descuento = webClient.get()
                    .uri("/producto/" + idProducto)
                    .retrieve()
                    .bodyToMono(DescuentoDTO.class)
                    .block();

            if (descuento != null && descuento.getPorcentajeDescuento() != null) {
                double rebaja = producto.getPrecioMayorista() * (descuento.getPorcentajeDescuento() / 100.0);
                int precioFinal = (int) (producto.getPrecioMayorista() - rebaja);

                producto.setPrecioMayorista(precioFinal);
            }
        } catch (Exception e) {
            System.out.println("aviso: no se ha aplicado el descuentos al producto " + idProducto);
        }

        return producto;
    }
}