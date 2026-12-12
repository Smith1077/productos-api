package pe.edu.tecsup.productsapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.tecsup.productsapi.model.Pedido;

import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @EntityGraph(attributePaths = {"cliente", "detalles.producto"})
    @Query("select p from Pedido p where p.id = :id")
    Optional<Pedido> buscarCompletoPorId(@Param("id") Long id);

    @EntityGraph(attributePaths = "cliente")
    Page<Pedido> findByClienteId(Long clienteId, Pageable pageable);
}
