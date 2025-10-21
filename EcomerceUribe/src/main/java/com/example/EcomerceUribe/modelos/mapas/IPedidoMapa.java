package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IPedidoMapa {
    PedidoDTO pedidoToPedidoDTO(Pedido pedido);
    List<PedidoDTO> pedidosToPedidoDTOs(List<Pedido> pedidos);
}

