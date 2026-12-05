package com.example.demo.controller.auth;

import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.LoginResponse;
import com.example.demo.service.auth.AuthService;
import com.example.demo.dto.common.ResponseApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController implements AuthApi {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /** Devuelve el token de acceso si las credenciales son válidas. */
    @Override
    public ResponseEntity<ResponseApi<LoginResponse>> login(LoginRequest request) {
        return ResponseEntity.ok(ResponseApi.success(authService.login(request), "Inicio de sesión correcto"));
    }
}
