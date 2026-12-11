package pe.edu.tecsup.productsapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DetallePedidoRequest(
        @NotNull @Positive Long productoId,
        @NotNull @Min(1) Integer cantidad
) {
}
