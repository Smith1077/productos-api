package pe.edu.tecsup.productsapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.tecsup.productsapi.dto.PedidoResumenResponse;
import pe.edu.tecsup.productsapi.service.PedidoService;

@RestController
@RequestMapping("/api/clientes/{id}/pedidos")
@RequiredArgsConstructor
public class ClientePedidoController {

    private final PedidoService service;

    @GetMapping
    public Page<PedidoResumenResponse> listarPorCliente(
            @PathVariable("id") Long clienteId,
            @PageableDefault(size = 5, sort = {"fecha", "id"},
                    direction = Sort.Direction.DESC) Pageable pageable) {
        return service.listarPorCliente(clienteId, pageable);
    }
}
