package com.sanju.sass.repository.tenant;

import com.sanju.sass.domain.tenant.Tenant;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.sanju.sass.domain.tenant.TenantStatus;
import com.sanju.sass.domain.tenant.SubscriptionPlan;

public interface TenantRepository extends JpaRepository<Tenant, String> {

    Optional<Tenant> findBySubdomain(String subdomain);

    boolean existsBySubdomain(String subdomain);

    Page<Tenant> findByStatusAndSubscriptionPlan(
            TenantStatus status,
            SubscriptionPlan subscriptionPlan,
            Pageable pageable
    );

    Page<Tenant> findAll(Pageable pageable);



}
