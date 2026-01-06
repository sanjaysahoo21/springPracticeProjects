package com.sanju.sass.repository.user;

import com.sanju.sass.domain.user.User;
import com.sanju.sass.domain.user.UserRole;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

    // Used for tenant login
    Optional<User> findByEmailAndTenantId(String email, String tenantId);

    // Used for super_admin login (tenant_id IS NULL)
    Optional<User> findByEmailAndTenantIdIsNull(String email);

    // Count users per tenant (subscription limit)
    long countByTenantId(String tenantId);

    // List users in tenant
    List<User> findByTenantId(String tenantId);

    // Check if email exists in tenant
    boolean existsByTenantIdAndEmail(String tenantId, String email);

    // filter by role in tenant
    List<User> findByTenantIdAndRole(String tenantId, UserRole role);

}
