package co.edu.sena.adso.stocktech_backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.sena.adso.stocktech_backend.dto.AuthResponse;
import co.edu.sena.adso.stocktech_backend.dto.LoginRequest;
import co.edu.sena.adso.stocktech_backend.dto.RegisterRequest;
import co.edu.sena.adso.stocktech_backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
      authService.register(request);
      return ResponseEntity.status(HttpStatus.SC_CREATED).body("Usuario registrado correctamente");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
       AuthResponse response = authService.login(request);
       return ResponseEntity.ok(response);
    }   

}
