package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Producto;
import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.modelos.mapas.IProductoMapa;
import com.example.EcomerceUribe.repositorios.IProductoRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {

    private final IProductoRepositorio productoRepositorio;
    private final IProductoMapa productoMapa;

    public ProductoServicio(IProductoRepositorio productoRepositorio, IProductoMapa productoMapa) {
        this.productoRepositorio = productoRepositorio;
        this.productoMapa = productoMapa;
    }

    public List<ProductoDTO> listarProductos() {
        List<Producto> productos = productoRepositorio.findAll();
        return productoMapa.productosToProductoDTOs(productos);
    }

    public ProductoDTO buscarPorId(Integer id) {
        Optional<Producto> producto = productoRepositorio.findById(id);
        return producto.map(productoMapa::productoToProductoDTO).orElse(null);
    }

    public Producto guardarProducto(Producto producto) {
        return productoRepositorio.save(producto);
    }

    public void eliminarProducto(Integer id) {
        productoRepositorio.deleteById(id);
    }

    public List<ProductoDTO> buscarPorMarca(String marca) {
        List<Producto> productos = productoRepositorio.findByMarca(marca);
        return productoMapa.productosToProductoDTOs(productos);
    }

    public List<ProductoDTO> buscarPorCategoria(String categoria) {
        List<Producto> productos = productoRepositorio.findByCategoria(categoria);
        return productoMapa.productosToProductoDTOs(productos);
    }
}

