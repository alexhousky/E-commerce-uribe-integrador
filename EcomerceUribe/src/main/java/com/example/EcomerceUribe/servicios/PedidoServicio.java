package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.mapas.IPedidoMapa;
import com.example.EcomerceUribe.repositorios.IPedidoRepositorio;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoServicio {

    private final IPedidoRepositorio pedidoRepositorio;
    private final IPedidoMapa pedidoMapa;

    public PedidoServicio(IPedidoRepositorio pedidoRepositorio, IPedidoMapa pedidoMapa) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.pedidoMapa = pedidoMapa;
    }

    public List<PedidoDTO> listarPedidos() {
        List<Pedido> pedidos = pedidoRepositorio.findAll();
        return pedidoMapa.pedidosToPedidoDTOs(pedidos);
    }

    public PedidoDTO buscarPorId(Integer id) {
        Optional<Pedido> pedido = pedidoRepositorio.findById(id);
        return pedido.map(pedidoMapa::pedidoToPedidoDTO).orElse(null);
    }

    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepositorio.save(pedido);
    }

    public void eliminarPedido(Integer id) {
        pedidoRepositorio.deleteById(id);
    }

    public List<PedidoDTO> buscarPorFechaCreacion(LocalDate fecha) {
        List<Pedido> pedidos = pedidoRepositorio.findByFechaCreacion(fecha);
        return pedidoMapa.pedidosToPedidoDTOs(pedidos);
    }
}

