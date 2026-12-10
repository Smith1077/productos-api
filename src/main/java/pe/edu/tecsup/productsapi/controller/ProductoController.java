package pe.edu.tecsup.productsapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.productsapi.dto.ProductoRequest;
import pe.edu.tecsup.productsapi.dto.ProductoResponse;
import pe.edu.tecsup.productsapi.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService service;

//    @GetMapping
//    public List<ProductoResponse> listar(@RequestParam(required = false) String nombre) {
//        return service.listar(nombre);
//    }

    @GetMapping
    public Page<ProductoResponse> listar (
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Long categoriaId,
            @PageableDefault(size = 5, sort = "nombre") Pageable pageable
            ){
        return service.listar(nombre, categoriaId, pageable);
    }

    @GetMapping("/{id}")
    public ProductoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(
            @Valid @RequestBody ProductoRequest request) {
        ProductoResponse creado = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ProductoResponse actualizar(@PathVariable Long id,
                                       @Valid @RequestBody ProductoRequest request){
        return service.actualizar(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

    @GetMapping("/stock-bajo")
    public List<ProductoResponse> stockBajo(
            @RequestParam(defaultValue = "5") int minimo){
        return service.stockBajo(minimo);
    }
}
