CREATE TABLE projects (
                          id VARCHAR(36) PRIMARY KEY,
                          tenant_id VARCHAR(36) NOT NULL,
                          name VARCHAR(255) NOT NULL,
                          description TEXT,
                          status VARCHAR(20) NOT NULL CHECK (status IN ('active', 'archived', 'completed')),
                          created_by VARCHAR(36) NOT NULL,
                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_projects_tenant
                              FOREIGN KEY (tenant_id)
                                  REFERENCES tenants(id)
                                  ON DELETE CASCADE,

                          CONSTRAINT fk_projects_created_by
                              FOREIGN KEY (created_by)
                                  REFERENCES users(id)
                                  ON DELETE SET NULL
);

CREATE INDEX idx_projects_tenant_id
    ON projects(tenant_id);
