package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.servicios.PedidoServicio;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoControlador {

    private final PedidoServicio pedidoServicio;

    public PedidoControlador(PedidoServicio pedidoServicio) {
        this.pedidoServicio = pedidoServicio;
    }

    @GetMapping
    public List<PedidoDTO> listarPedidos() {
        return pedidoServicio.listarPedidos();
    }

    @GetMapping("/{id}")
    public PedidoDTO buscarPorId(@PathVariable Integer id) {
        return pedidoServicio.buscarPorId(id);
    }

    @PostMapping
    public Pedido guardarPedido(@RequestBody Pedido pedido) {
        return pedidoServicio.guardarPedido(pedido);
    }

    @DeleteMapping("/{id}")
    public void eliminarPedido(@PathVariable Integer id) {
        pedidoServicio.eliminarPedido(id);
    }

    @GetMapping("/fecha/{fecha}")
    public List<PedidoDTO> buscarPorFecha(@PathVariable String fecha) {
        LocalDate fechaCreacion = LocalDate.parse(fecha);
        return pedidoServicio.buscarPorFechaCreacion(fechaCreacion);
    }
}
