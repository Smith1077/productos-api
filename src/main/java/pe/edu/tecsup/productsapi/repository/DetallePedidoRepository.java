package pe.edu.tecsup.productsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productsapi.model.DetallePedido;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
}
