package pe.edu.tecsup.productsapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.tecsup.productsapi.dto.ProductoRequest;
import pe.edu.tecsup.productsapi.dto.ProductoResponse;
import pe.edu.tecsup.productsapi.mapper.ProductoMapper;
import pe.edu.tecsup.productsapi.model.Categoria;
import pe.edu.tecsup.productsapi.model.Producto;
import pe.edu.tecsup.productsapi.repository.CategoriaRepository;
import pe.edu.tecsup.productsapi.repository.ProductoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)

public class ProductoService {

    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper mapper;

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoría no encontrada"));

        Producto producto = mapper.toEntity(request);
        producto.setCategoria(categoria);
        Producto guardado = repository.save(producto);
        log.info("Producto creado con id {}", guardado.getId());
        return mapper.toResponse(guardado);
    }

    public Page<ProductoResponse> listar(String nombre, Long categoriaId, Pageable pageable){
        Page<Producto> pagina;
        if (nombre != null && !nombre.isBlank()){
            pagina = repository.findByNombreContainingIgnoreCase(nombre, pageable);
        } else if (categoriaId!=null) {
            pagina = repository.findByCategoriaId(categoriaId,pageable);
        }else {
            pagina = repository.findAll(pageable);
        }
        return pagina.map(mapper::toResponse);
    }


    public ProductoResponse buscar(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> {
                    log.warn("Producto {} no encontrado", id);
                    return new ResponseStatusException( HttpStatus.NOT_FOUND, "Producto no encontrado");
                });
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request){
        Producto producto = repository.findById(id)
                .orElseThrow(()->{
                    log.warn("Producto {} no encontrado", id);
                    return new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Producto no encontrado");
                        });

        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoría no encontrada"));

        mapper.updateEntity(request, producto);
        producto.setCategoria(categoria);

        Producto guardado = repository.save(producto);
        log.info("Producto {} actualizado", guardado.getId());
        return mapper.toResponse(guardado);
    }

    @Transactional
    public void eliminar(Long id){
        if (!repository.existsById(id)){
            log.warn("Producto {} no encontrado", id);
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
        repository.deleteById(id);
        log.info("Producto {} eliminado",id);
    }

    public List<ProductoResponse> stockBajo(int minimo){
        return repository.buscarConStockBajo(minimo).stream()
                .map(mapper::toResponse)
                .toList();
    }
}
