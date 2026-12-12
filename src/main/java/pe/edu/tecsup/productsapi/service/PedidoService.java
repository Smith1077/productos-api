package pe.edu.tecsup.productsapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.tecsup.productsapi.dto.DetallePedidoRequest;
import pe.edu.tecsup.productsapi.dto.PedidoRequest;
import pe.edu.tecsup.productsapi.dto.PedidoResponse;
import pe.edu.tecsup.productsapi.dto.PedidoResumenResponse;
import pe.edu.tecsup.productsapi.mapper.PedidoMapper;
import pe.edu.tecsup.productsapi.model.Cliente;
import pe.edu.tecsup.productsapi.model.DetallePedido;
import pe.edu.tecsup.productsapi.model.Pedido;
import pe.edu.tecsup.productsapi.model.Producto;
import pe.edu.tecsup.productsapi.repository.ClienteRepository;
import pe.edu.tecsup.productsapi.repository.PedidoRepository;
import pe.edu.tecsup.productsapi.repository.ProductoRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PedidoMapper mapper;

    public PedidoResponse buscar(Long id) {
        return pedidoRepository.buscarCompletoPorId(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> {
                    log.warn("Pedido {} no encontrado", id);
                    return new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Pedido no encontrado");
                });
    }

    public Page<PedidoResumenResponse> listarPorCliente(Long clienteId, Pageable pageable) {
        if (!clienteRepository.existsById(clienteId)) {
            log.warn("Cliente {} no encontrado", clienteId);
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Cliente no encontrado");
        }

        Pageable ordenado = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by(Sort.Order.desc("fecha"), Sort.Order.desc("id")));
        return pedidoRepository.findByClienteId(clienteId, ordenado)
                .map(mapper::toResumenResponse);
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        Set<Long> productoIds = new LinkedHashSet<>();
        for (DetallePedidoRequest item : request.items()) {
            productoIds.add(item.productoId());
        }

        List<Producto> productos = productoRepository.findAllByIdsForUpdate(productoIds);
        Map<Long, Producto> productosPorId = new HashMap<>();
        for (Producto producto : productos) {
            productosPorId.put(producto.getId(), producto);
        }

        for (Long productoId : productoIds) {
            if (!productosPorId.containsKey(productoId)) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto " + productoId + " no encontrado");
            }
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDateTime.now());
        BigDecimal total = BigDecimal.ZERO;

        for (DetallePedidoRequest item : request.items()) {
            Producto producto = productosPorId.get(item.productoId());
            if (producto.getStock() < item.cantidad()) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Stock insuficiente para el producto " + producto.getId());
            }

            producto.setStock(producto.getStock() - item.cantidad());

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            pedido.agregarDetalle(detalle);

            total = total.add(producto.getPrecio()
                    .multiply(BigDecimal.valueOf(item.cantidad())));
        }

        pedido.setTotal(total);
        Pedido guardado = pedidoRepository.save(pedido);
        log.info("Pedido creado con id {}", guardado.getId());
        return mapper.toResponse(guardado);
    }
}
