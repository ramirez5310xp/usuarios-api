package com.example.demo.controller.producto;

import com.example.demo.dto.common.ResponseApi;
import com.example.demo.dto.producto.ProductoDTO;
import com.example.demo.dto.producto.ProductoRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Gestión de productos; requiere autenticación")
public interface ProductoApi {
    @GetMapping
    @Operation(summary = "Listar productos")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Lista de productos"), @ApiResponse(responseCode = "401", description = "Token inválido o ausente")})
    ResponseEntity<ResponseApi<List<ProductoDTO>>> listar();

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Producto encontrado"), @ApiResponse(responseCode = "404", description = "Producto no encontrado"), @ApiResponse(responseCode = "401", description = "Token inválido o ausente")})
    ResponseEntity<ResponseApi<ProductoDTO>> buscar(@PathVariable Long id);

    @PostMapping
    @Operation(summary = "Crear producto (solo ADMIN)")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Producto creado"), @ApiResponse(responseCode = "400", description = "Datos inválidos"), @ApiResponse(responseCode = "401", description = "Token inválido o ausente"), @ApiResponse(responseCode = "403", description = "Se requiere rol ADMIN")})
    ResponseEntity<ResponseApi<ProductoDTO>> crear(@RequestBody ProductoRequest request);

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto (solo ADMIN)")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Producto actualizado"), @ApiResponse(responseCode = "400", description = "Datos inválidos"), @ApiResponse(responseCode = "404", description = "Producto no encontrado"), @ApiResponse(responseCode = "401", description = "Token inválido o ausente"), @ApiResponse(responseCode = "403", description = "Se requiere rol ADMIN")})
    ResponseEntity<ResponseApi<ProductoDTO>> actualizar(@PathVariable Long id, @RequestBody ProductoRequest request);

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto (solo ADMIN)")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Producto eliminado"), @ApiResponse(responseCode = "404", description = "Producto no encontrado"), @ApiResponse(responseCode = "401", description = "Token inválido o ausente"), @ApiResponse(responseCode = "403", description = "Se requiere rol ADMIN")})
    ResponseEntity<ResponseApi<Void>> eliminar(@PathVariable Long id);
}
