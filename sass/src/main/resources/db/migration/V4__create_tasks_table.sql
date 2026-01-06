CREATE TABLE tasks (
                       id VARCHAR(36) PRIMARY KEY,
                       project_id VARCHAR(36) NOT NULL,
                       tenant_id VARCHAR(36) NOT NULL,
                       title VARCHAR(255) NOT NULL,
                       description TEXT,
                       status VARCHAR(20) NOT NULL CHECK (status IN ('todo', 'in_progress', 'completed')),
                       priority VARCHAR(20) NOT NULL CHECK (priority IN ('low', 'medium', 'high')),
                       assigned_to VARCHAR(36),
                       due_date DATE,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                       CONSTRAINT fk_tasks_project
                           FOREIGN KEY (project_id)
                               REFERENCES projects(id)
                               ON DELETE CASCADE,

                       CONSTRAINT fk_tasks_tenant
                           FOREIGN KEY (tenant_id)
                               REFERENCES tenants(id)
                               ON DELETE CASCADE,

                       CONSTRAINT fk_tasks_assigned_to
                           FOREIGN KEY (assigned_to)
                               REFERENCES users(id)
                               ON DELETE SET NULL
);

CREATE INDEX idx_tasks_tenant_project
    ON tasks(tenant_id, project_id);
