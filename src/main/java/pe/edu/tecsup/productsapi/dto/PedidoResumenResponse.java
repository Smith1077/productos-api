package pe.edu.tecsup.productsapi.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResumenResponse(
        Long id,
        LocalDateTime fecha,
        BigDecimal total,
        ClienteResponse cliente
) {
}
