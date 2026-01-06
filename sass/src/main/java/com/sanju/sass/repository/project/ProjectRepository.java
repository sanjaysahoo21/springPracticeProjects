package com.sanju.sass.repository.project;

import com.sanju.sass.domain.project.Project;
import com.sanju.sass.domain.project.ProjectStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, String> {

    // Used to enforce project limit per tenant
    long countByTenantId(String tenantId);

    // List all projects for a tenant
    List<Project> findByTenantId(String tenantId);

    // Filter by status within tenant
    List<Project> findByTenantIdAndStatus(String tenantId, ProjectStatus status);

    // Search by name within tenant (case-insensitive)
    List<Project> findByTenantIdAndNameContainingIgnoreCase(String tenantId, String name);

    // Find project safely within tenant
    Optional<Project> findByIdAndTenantId(String id, String tenantId);

}
