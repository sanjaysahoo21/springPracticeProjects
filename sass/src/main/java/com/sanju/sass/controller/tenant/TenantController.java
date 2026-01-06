package com.sanju.sass.controller.tenant;

import com.sanju.sass.domain.tenant.Tenant;
import com.sanju.sass.domain.user.User;
import com.sanju.sass.repository.project.ProjectRepository;
import com.sanju.sass.repository.task.TaskRepository;
import com.sanju.sass.repository.tenant.TenantRepository;
import com.sanju.sass.repository.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import com.sanju.sass.controller.tenant.dto.UpdateTenantRequest;
import com.sanju.sass.domain.tenant.TenantStatus;
import com.sanju.sass.domain.tenant.SubscriptionPlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;

import java.util.Map;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public TenantController(
            TenantRepository tenantRepository,
            UserRepository userRepository,
            ProjectRepository projectRepository,
            TaskRepository taskRepository
    ) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    /**
     * API 5: Get Tenant Details
     */
    @GetMapping("/{tenantId}")
    public ResponseEntity<?> getTenantById(@PathVariable String tenantId) {

        // 1. Get current authenticated user
        String currentUserId = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new IllegalStateException("User not found"));

        // 2. Authorization check
        if (!currentUser.getRole().name().equals("super_admin")) {

            // tenant_admin or user
            if (currentUser.getTenantId() == null ||
                    !currentUser.getTenantId().equals(tenantId)) {
                return ResponseEntity.status(403).body(
                        Map.of(
                                "success", false,
                                "message", "Unauthorized access"
                        )
                );
            }
        }

        // 3. Fetch tenant
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new IllegalStateException("Tenant not found"));

        // 4. Stats
        long totalUsers = userRepository.countByTenantId(tenantId);
        long totalProjects = projectRepository.countByTenantId(tenantId);
        long totalTasks = taskRepository
                .findByProjectIdAndTenantId(null, tenantId)
                .size(); // safe for now (will optimize later)

        // 5. Response
        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "data", Map.of(
                                "id", tenant.getId(),
                                "name", tenant.getName(),
                                "subdomain", tenant.getSubdomain(),
                                "status", tenant.getStatus(),
                                "subscriptionPlan", tenant.getSubscriptionPlan(),
                                "maxUsers", tenant.getMaxUsers(),
                                "maxProjects", tenant.getMaxProjects(),
                                "createdAt", tenant.getCreatedAt(),
                                "stats", Map.of(
                                        "totalUsers", totalUsers,
                                        "totalProjects", totalProjects,
                                        "totalTasks", totalTasks
                                )
                        )
                )
        );
    }

    @PutMapping("/{tenantId}")
    public ResponseEntity<?> updateTenant(
            @PathVariable String tenantId,
            @RequestBody UpdateTenantRequest request
    ) {

        String currentUserId = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new IllegalStateException("User not found"));

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new IllegalStateException("Tenant not found"));

        // USER role not allowed
        if (currentUser.getRole().name().equals("user")) {
            return ResponseEntity.status(403).body(
                    Map.of("success", false, "message", "Forbidden")
            );
        }

        // tenant_admin restrictions
        if (currentUser.getRole().name().equals("tenant_admin")) {

            if (!tenantId.equals(currentUser.getTenantId())) {
                return ResponseEntity.status(403).body(
                        Map.of("success", false, "message", "Unauthorized access")
                );
            }

            // tenant_admin can update ONLY name
            if (request.getName() != null) {
                tenant.setName(request.getName());
            }

            if (request.getStatus() != null ||
                    request.getSubscriptionPlan() != null ||
                    request.getMaxUsers() != null ||
                    request.getMaxProjects() != null) {

                return ResponseEntity.status(403).body(
                        Map.of(
                                "success", false,
                                "message", "Tenant admin cannot update plan or limits"
                        )
                );
            }
        }

        // super_admin can update all fields
        if (currentUser.getRole().name().equals("super_admin")) {

            if (request.getName() != null)
                tenant.setName(request.getName());

            if (request.getStatus() != null)
                tenant.setStatus(
                        Enum.valueOf(
                                com.sanju.sass.domain.tenant.TenantStatus.class,
                                request.getStatus()
                        )
                );

            if (request.getSubscriptionPlan() != null)
                tenant.setSubscriptionPlan(
                        Enum.valueOf(
                                com.sanju.sass.domain.tenant.SubscriptionPlan.class,
                                request.getSubscriptionPlan()
                        )
                );

            if (request.getMaxUsers() != null)
                tenant.setMaxUsers(request.getMaxUsers());

            if (request.getMaxProjects() != null)
                tenant.setMaxProjects(request.getMaxProjects());
        }

        tenantRepository.save(tenant);

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "message", "Tenant updated successfully",
                        "data", Map.of(
                                "id", tenant.getId(),
                                "name", tenant.getName(),
                                "updatedAt", tenant.getUpdatedAt()
                        )
                )
        );
    }

    /**
     * API 7: List All Tenants (SUPER_ADMIN only)
     */
    @GetMapping
    public ResponseEntity<?> listAllTenants(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String subscriptionPlan
    ) {

        String currentUserId = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new IllegalStateException("User not found"));

        // SUPER_ADMIN check
        if (!currentUser.getRole().name().equals("super_admin")) {
            return ResponseEntity.status(403).body(
                    Map.of("success", false, "message", "Forbidden")
            );
        }

        Pageable pageable = PageRequest.of(page - 1, Math.min(limit, 100),
                Sort.by("createdAt").descending());

        Page<Tenant> tenantPage;

        if (status != null && subscriptionPlan != null) {
            tenantPage = tenantRepository.findByStatusAndSubscriptionPlan(
                    TenantStatus.valueOf(status),
                    SubscriptionPlan.valueOf(subscriptionPlan),
                    pageable
            );
        } else {
            tenantPage = tenantRepository.findAll(pageable);
        }

        List<Map<String, Object>> tenants = tenantPage.getContent().stream()
                .map(tenant -> Map.of(
                        "id", tenant.getId(),
                        "name", tenant.getName(),
                        "subdomain", tenant.getSubdomain(),
                        "status", tenant.getStatus(),
                        "subscriptionPlan", tenant.getSubscriptionPlan(),
                        "totalUsers", userRepository.countByTenantId(tenant.getId()),
                        "totalProjects", projectRepository.countByTenantId(tenant.getId()),
                        "createdAt", tenant.getCreatedAt()
                ))
                .toList();

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "data", Map.of(
                                "tenants", tenants,
                                "pagination", Map.of(
                                        "currentPage", page,
                                        "totalPages", tenantPage.getTotalPages(),
                                        "totalTenants", tenantPage.getTotalElements(),
                                        "limit", limit
                                )
                        )
                )
        );
    }


}
