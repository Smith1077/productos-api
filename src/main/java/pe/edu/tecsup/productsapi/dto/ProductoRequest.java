package pe.edu.tecsup.productsapi.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductoRequest(

        @NotBlank @Size (min = 3, max = 80) String nombre,
        @NotNull @Positive BigDecimal precio,
        @NotNull @Min(0) Integer stock,
        @NotNull Long categoriaId
        )
{
}
