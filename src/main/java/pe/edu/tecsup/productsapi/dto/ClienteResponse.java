package pe.edu.tecsup.productsapi.dto;

public record ClienteResponse(
        Long id,
        String nombre,
        String email
) {
}
