package pe.edu.tecsup.productsapi.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        LocalDateTime fecha,
        BigDecimal total,
        Long clienteId,
        List<DetallePedidoResponse> items,
        ClienteResponse cliente
) {
}
