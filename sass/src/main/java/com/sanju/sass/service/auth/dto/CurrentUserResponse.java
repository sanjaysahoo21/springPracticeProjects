package com.sanju.sass.service.auth.dto;

public class CurrentUserResponse {

    private String id;
    private String email;
    private String fullName;
    private String role;
    private Boolean isActive;
    private TenantInfo tenant;

    public static class TenantInfo {
        public String id;
        public String name;
        public String subdomain;
        public String subscriptionPlan;
        public Integer maxUsers;
        public Integer maxProjects;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public TenantInfo getTenant() {
        return tenant;
    }

    public void setTenant(TenantInfo tenant) {
        this.tenant = tenant;
    }
}
