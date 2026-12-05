package com.example.demo.controller.producto;

import com.example.demo.dto.common.ResponseApi;
import com.example.demo.dto.producto.ProductoDTO;
import com.example.demo.dto.producto.ProductoRequest;
import com.example.demo.service.producto.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductoController implements ProductoApi {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    /** Devuelve todos los productos disponibles para el usuario autenticado. */
    @Override
    public ResponseEntity<ResponseApi<List<ProductoDTO>>> listar() {
        return ResponseEntity.ok(ResponseApi.success(service.listar(), "Productos listados correctamente"));
    }

    /** Busca un producto por su identificador. */
    @Override
    public ResponseEntity<ResponseApi<ProductoDTO>> buscar(Long id) {
        return ResponseEntity.ok(ResponseApi.success(service.buscar(id), "Producto encontrado"));
    }

    /** Crea un producto; Spring Security exige el rol ADMIN para esta ruta. */
    @Override
    public ResponseEntity<ResponseApi<ProductoDTO>> crear(ProductoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseApi.success(service.crear(request), "Producto creado correctamente"));
    }

    /** Actualiza un producto; Spring Security exige el rol ADMIN para esta ruta. */
    @Override
    public ResponseEntity<ResponseApi<ProductoDTO>> actualizar(Long id, ProductoRequest request) {
        return ResponseEntity.ok(ResponseApi.success(service.actualizar(id, request), "Producto actualizado correctamente"));
    }

    /** Elimina un producto; Spring Security exige el rol ADMIN para esta ruta. */
    @Override
    public ResponseEntity<ResponseApi<Void>> eliminar(Long id) {
        service.eliminar(id);
        return ResponseEntity.ok(ResponseApi.success(null, "Producto eliminado correctamente"));
    }
}
