package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.Producto;
import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.servicios.ProductoServicio;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoControlador {

    private final ProductoServicio productoServicio;

    public ProductoControlador(ProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }

    @GetMapping
    public List<ProductoDTO> listarProductos() {
        return productoServicio.listarProductos();
    }

    @GetMapping("/{id}")
    public ProductoDTO buscarPorId(@PathVariable Integer id) {
        return productoServicio.buscarPorId(id);
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoServicio.guardarProducto(producto);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Integer id) {
        productoServicio.eliminarProducto(id);
    }

    @GetMapping("/marca/{marca}")
    public List<ProductoDTO> buscarPorMarca(@PathVariable String marca) {
        return productoServicio.buscarPorMarca(marca);
    }

    @GetMapping("/categoria/{categoria}")
    public List<ProductoDTO> buscarPorCategoria(@PathVariable String categoria) {
        return productoServicio.buscarPorCategoria(categoria);
    }
}

