package com.sanju.sass.repository.task;

import com.sanju.sass.domain.task.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sanju.sass.domain.task.TaskPriority;
import com.sanju.sass.domain.task.TaskStatus;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, String> {
    // Count tasks in a project (used for stats)
    long countByProjectId(String projectId);

    // Find task safely within tenant
    Optional<Task> findByIdAndTenantId(String id, String tenantId);

    // List tasks for a project within tenant
    List<Task> findByProjectIdAndTenantId(String projectId, String tenantId);

    // Filter by status
    List<Task> findByProjectIdAndTenantIdAndStatus(
            String projectId,
            String tenantId,
            TaskStatus status
    );

    // Filter by assigned user
    List<Task> findByProjectIdAndTenantIdAndAssignedTo(
            String projectId,
            String tenantId,
            String assignedTo
    );

    // Filter by priority
    List<Task> findByProjectIdAndTenantIdAndPriority(
            String projectId,
            String tenantId,
            TaskPriority priority
    );

    // Search by title (case-insensitive)
    List<Task> findByProjectIdAndTenantIdAndTitleContainingIgnoreCase(
            String projectId,
            String tenantId,
            String title
    );
}
