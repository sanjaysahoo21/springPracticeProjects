package com.sanju.sass.controller.auth;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sanju.sass.security.jwt.JwtUtil;
import com.sanju.sass.service.auth.AuthService;
import com.sanju.sass.service.auth.dto.LoginRequest;
import com.sanju.sass.service.auth.dto.LoginResult;
import com.sanju.sass.service.tenant.TenantService;
import com.sanju.sass.service.tenant.dto.TenantRegistrationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final TenantService tenantService;
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(TenantService tenantService,
                          AuthService authService,
                          JwtUtil jwtUtil) {
        this.tenantService = tenantService;
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    /**
     * API 1: Register Tenant
     */
    @PostMapping("/register-tenant")
    public ResponseEntity<?> registerTenant(
            @RequestBody TenantRegistrationRequest request
    ) {

        tenantService.registerTenant(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "success", true,
                        "message", "Tenant registered successfully"
                ));
    }

    /**
     * API 2: Login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request
    ) {

        LoginResult result = authService.login(request);

        String token = jwtUtil.generateToken(
                result.getUserId(),
                result.getTenantId(),
                result.getRole().name()
        );

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "data", Map.of(
                                "user", Map.of(
                                        "id", result.getUserId(),
                                        "email", result.getEmail(),
                                        "fullName", result.getFullName(),
                                        "role", result.getRole(),
                                        "tenantId", result.getTenantId()
                                ),
                                "token", token,
                                "expiresIn", 86400
                        )
                )
        );
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {

        String userId = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "data", authService.getCurrentUser(userId)
                )
        );
    }


}
