package pe.edu.tecsup.productsapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.tecsup.productsapi.model.Producto;

import java.util.Collection;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    @Override
    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findByCategoriaId(Long categoriaId, Pageable pageable);

    @Query(value = "select * from productos where id in (:ids) order by id for update", nativeQuery = true)
    List<Producto> findAllByIdsForUpdate(@Param("ids") Collection<Long> ids);

    @Query("""
            select p from Producto p join fetch p.categoria
            where p.stock < :minimo
            order by p.stock
            """)
    List<Producto> buscarConStockBajo(@Param("minimo") int minimo);
}
