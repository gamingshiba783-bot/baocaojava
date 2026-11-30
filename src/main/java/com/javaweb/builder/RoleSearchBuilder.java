package com.javaweb.builder;

public class RoleSearchBuilder {

    private Long id;
    private String rolename;
    private String description;

    public RoleSearchBuilder(Builder builder) {
        this.id = builder.id;
        this.rolename = builder.rolename;
        this.description = builder.description;
    }

    public Long getId() {
        return id;
    }

    public String getRolename() {
        return rolename;
    }

    public String getDescription() {
        return description;
    }

    public static class Builder {

        private Long id;
        private String rolename;
        private String description;

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setRolename(String rolename) {
            this.rolename = rolename;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public RoleSearchBuilder build() {
            return new RoleSearchBuilder(this);
        }
    }
}