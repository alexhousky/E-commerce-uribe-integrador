package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.mapas.IClienteMapa;
import com.example.EcomerceUribe.repositorios.IClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    private final IClienteRepositorio clienteRepositorio;
    private final IClienteMapa clienteMapa;

    public ClienteServicio(IClienteRepositorio clienteRepositorio, IClienteMapa clienteMapa) {
        this.clienteRepositorio = clienteRepositorio;
        this.clienteMapa = clienteMapa;
    }

    public List<ClienteDTO> listarClientes() {
        List<Cliente> clientes = clienteRepositorio.findAll();
        return clienteMapa.clientesToClienteDTOs(clientes);
    }

    public ClienteDTO buscarPorId(Integer id) {
        Optional<Cliente> cliente = clienteRepositorio.findById(id);
        return cliente.map(clienteMapa::clienteToClienteDTO).orElse(null);
    }

    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    public void eliminarCliente(Integer id) {
        clienteRepositorio.deleteById(id);
    }

    public List<ClienteDTO> buscarPorCiudad(String ciudad) {
        List<Cliente> clientes = clienteRepositorio.findByCiudad(ciudad);
        return clienteMapa.clientesToClienteDTOs(clientes);
    }
}
