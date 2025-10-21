package com.example.EcomerceUribe.controladores;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.servicios.ClienteServicio;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteControlador {

    private final ClienteServicio clienteServicio;

    public ClienteControlador(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
    }

    @GetMapping
    public List<ClienteDTO> listarClientes() {
        return clienteServicio.listarClientes();
    }

    @GetMapping("/{id}")
    public ClienteDTO buscarPorId(@PathVariable Integer id) {
        return clienteServicio.buscarPorId(id);
    }

    @PostMapping
    public Cliente guardarCliente(@RequestBody Cliente cliente) {
        return clienteServicio.guardarCliente(cliente);
    }

    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Integer id) {
        clienteServicio.eliminarCliente(id);
    }

    @GetMapping("/ciudad/{ciudad}")
    public List<ClienteDTO> buscarPorCiudad(@PathVariable String ciudad) {
        return clienteServicio.buscarPorCiudad(ciudad);
    }
}

