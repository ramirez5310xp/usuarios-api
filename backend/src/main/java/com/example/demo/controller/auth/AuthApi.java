package com.example.demo.controller.auth;

import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.LoginResponse;
import com.example.demo.dto.common.ResponseApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Inicio de sesión y emisión de JWT")
public interface AuthApi {

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener un JWT")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Credenciales correctas; devuelve un JWT"),
            @ApiResponse(responseCode = "400", description = "Falta correo o contraseña"),
            @ApiResponse(responseCode = "401", description = "Credenciales incorrectas o cuenta inactiva")
    })
    ResponseEntity<ResponseApi<LoginResponse>> login(@RequestBody LoginRequest request);
}
