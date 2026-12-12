package pe.edu.tecsup.productsapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.tecsup.productsapi.dto.DetallePedidoResponse;
import pe.edu.tecsup.productsapi.dto.ClienteResponse;
import pe.edu.tecsup.productsapi.dto.PedidoResponse;
import pe.edu.tecsup.productsapi.dto.PedidoResumenResponse;
import pe.edu.tecsup.productsapi.model.DetallePedido;
import pe.edu.tecsup.productsapi.model.Cliente;
import pe.edu.tecsup.productsapi.model.Pedido;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "items", source = "detalles")
    PedidoResponse toResponse(Pedido pedido);

    PedidoResumenResponse toResumenResponse(Pedido pedido);

    ClienteResponse toClienteResponse(Cliente cliente);

    @Mapping(target = "productoId", source = "producto.id")
    @Mapping(target = "productoNombre", source = "producto.nombre")
    DetallePedidoResponse toDetalleResponse(DetallePedido detalle);
}
