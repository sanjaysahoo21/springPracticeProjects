package com.sanju.sass.service.tenant;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.sanju.sass.domain.tenant.SubscriptionPlan;
import com.sanju.sass.domain.tenant.Tenant;
import com.sanju.sass.domain.tenant.TenantStatus;
import com.sanju.sass.domain.user.User;
import com.sanju.sass.domain.user.UserRole;
import com.sanju.sass.repository.tenant.TenantRepository;
import com.sanju.sass.repository.user.UserRepository;
import com.sanju.sass.service.tenant.dto.TenantRegistrationRequest;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public TenantService(TenantRepository tenantRepository,
                         UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Register a new tenant with tenant_admin user.
     * MUST be transactional.
     */
    @Transactional
    public void registerTenant(TenantRegistrationRequest request) {

        // 1. Check subdomain uniqueness
        if (tenantRepository.existsBySubdomain(request.getSubdomain())) {
            throw new IllegalStateException("Subdomain already exists");
        }

        // 2. Create Tenant
        String tenantId = UUID.randomUUID().toString();

        Tenant tenant = new Tenant();
        tenant.setId(tenantId);
        tenant.setName(request.getTenantName());
        tenant.setSubdomain(request.getSubdomain());
        tenant.setStatus(TenantStatus.active);
        tenant.setSubscriptionPlan(SubscriptionPlan.free);
        tenant.setMaxUsers(5);
        tenant.setMaxProjects(3);
        tenant.setCreatedAt(LocalDateTime.now());
        tenant.setUpdatedAt(LocalDateTime.now());

        tenantRepository.save(tenant);

        // 3. Create Tenant Admin User
        User admin = new User();
        admin.setId(UUID.randomUUID().toString());
        admin.setTenantId(tenantId);
        admin.setEmail(request.getAdminEmail());
        admin.setPasswordHash(
                passwordEncoder.encode(request.getAdminPassword())
        );
        admin.setFullName(request.getAdminFullName());
        admin.setRole(UserRole.tenant_admin);
        admin.setActive(true);
        admin.setCreatedAt(LocalDateTime.now());
        admin.setUpdatedAt(LocalDateTime.now());

        userRepository.save(admin);
    }

}
