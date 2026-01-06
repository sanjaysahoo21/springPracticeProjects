package com.sanju.sass.service.auth;

import com.sanju.sass.domain.tenant.Tenant;
import com.sanju.sass.domain.user.User;
import com.sanju.sass.repository.tenant.TenantRepository;
import com.sanju.sass.repository.user.UserRepository;
import com.sanju.sass.service.auth.dto.LoginRequest;
import com.sanju.sass.service.auth.dto.LoginResult;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.sanju.sass.service.auth.dto.CurrentUserResponse;

@Service
public class AuthService {
    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(TenantRepository tenantRepository,
                       UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Login logic without JWT (yet).
     */
    public LoginResult login(LoginRequest request) {

        // 1. Super Admin login (no tenant)
        if (request.getTenantSubdomain() == null || request.getTenantSubdomain().isBlank()) {

            User user = userRepository
                    .findByEmailAndTenantIdIsNull(request.getEmail())
                    .orElseThrow(() -> new IllegalStateException("Invalid credentials"));

            verifyPassword(request.getPassword(), user.getPasswordHash());

            return buildResult(user);
        }

        // 2. Tenant login
        Tenant tenant = tenantRepository
                .findBySubdomain(request.getTenantSubdomain())
                .orElseThrow(() -> new IllegalStateException("Tenant not found"));

        if (!"active".equalsIgnoreCase(tenant.getStatus().name())) {
            throw new IllegalStateException("Tenant is not active");
        }

        User user = userRepository
                .findByEmailAndTenantId(request.getEmail(), tenant.getId())
                .orElseThrow(() -> new IllegalStateException("Invalid credentials"));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new IllegalStateException("User account inactive");
        }

        verifyPassword(request.getPassword(), user.getPasswordHash());

        return buildResult(user);
    }

    // ===== Helper methods =====

    private void verifyPassword(String rawPassword, String storedHash) {
        if (!passwordEncoder.matches(rawPassword, storedHash)) {
            throw new IllegalStateException("Invalid credentials");
        }
    }


    private LoginResult buildResult(User user) {
        LoginResult result = new LoginResult();
        result.setUserId(user.getId());
        result.setEmail(user.getEmail());
        result.setFullName(user.getFullName());
        result.setRole(user.getRole());
        result.setTenantId(user.getTenantId());
        return result;
    }

    public CurrentUserResponse getCurrentUser(String userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("User not found"));

        CurrentUserResponse response = new CurrentUserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFullName(user.getFullName());
        response.setRole(user.getRole().name());
        response.setActive(user.getActive());

        if (user.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(user.getTenantId())
                    .orElseThrow(() -> new IllegalStateException("Tenant not found"));

            CurrentUserResponse.TenantInfo tenantInfo =
                    new CurrentUserResponse.TenantInfo();

            tenantInfo.id = tenant.getId();
            tenantInfo.name = tenant.getName();
            tenantInfo.subdomain = tenant.getSubdomain();
            tenantInfo.subscriptionPlan = tenant.getSubscriptionPlan().name();
            tenantInfo.maxUsers = tenant.getMaxUsers();
            tenantInfo.maxProjects = tenant.getMaxProjects();

            response.setTenant(tenantInfo);
        }

        return response;
    }

}
