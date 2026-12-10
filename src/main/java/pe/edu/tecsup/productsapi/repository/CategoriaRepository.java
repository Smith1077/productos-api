package pe.edu.tecsup.productsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productsapi.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
