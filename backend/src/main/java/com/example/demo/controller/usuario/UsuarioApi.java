package com.example.demo.controller.usuario;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.common.ResponseApi;
import com.example.demo.dto.usuario.UsuarioDTO;
import com.example.demo.dto.usuario.UsuarioRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Operaciones CRUD de usuarios")
public interface UsuarioApi {

//listar todos los usuarios
    @Operation(summary = "Listar usuarios")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Usuarios listados correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    ResponseEntity<ResponseApi<List<UsuarioDTO>>> listar();

//buscar por id
    @Operation(summary = "Buscar un usuario por su id")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    ResponseEntity<ResponseApi<UsuarioDTO>> buscar(@PathVariable Long id);
//crear un usuario

    @Operation(summary = "Crear un usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Usuario creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    ResponseEntity<ResponseApi<UsuarioDTO>> crear(@RequestBody UsuarioRequest request);

//actualizar un usuario
    @Operation(summary = "Actualizar un usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    ResponseEntity<ResponseApi<UsuarioDTO>> actualizar(@PathVariable Long id, @RequestBody UsuarioRequest request);

//eliminar un usuario
    @Operation(summary = "Eliminar un usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Usuario eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<ResponseApi<Void>> eliminar(@PathVariable Long id);
}
