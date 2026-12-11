package pe.edu.tecsup.productsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productsapi.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
