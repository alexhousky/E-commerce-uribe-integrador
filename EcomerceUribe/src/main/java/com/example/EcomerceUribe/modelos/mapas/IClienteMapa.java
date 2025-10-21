package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IClienteMapa {
    ClienteDTO clienteToClienteDTO(Cliente cliente);
    List<ClienteDTO> clientesToClienteDTOs(List<Cliente> clientes);
}

