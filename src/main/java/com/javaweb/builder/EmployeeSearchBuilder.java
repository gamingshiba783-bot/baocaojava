package com.javaweb.builder;

import java.time.LocalDate;

public class EmployeeSearchBuilder {
    private Long id;
    private String employeecode;
    private String fullname;
    private LocalDate dataofbirth;
    private String gender;
    private String address;
    private String phone;
    private String email;
    private LocalDate hiredate;
    private Integer status;

    public EmployeeSearchBuilder(Builder builder) {
        this.id = builder.id;
        this.employeecode = builder.employeecode;
        this.fullname = builder.fullname;
        this.dataofbirth = builder.dataofbirth;
        this.gender = builder.gender;
        this.address = builder.address;
        this.phone = builder.phone;
        this.email = builder.email;
        this.hiredate = builder.hiredate;
        this.status = builder.status;
    }

    public Long getId() {
        return id;
    }

    public String getEmployeecode() {
        return employeecode;
    }

    public String getFullname() {
        return fullname;
    }

    public LocalDate getDataofbirth() {
        return dataofbirth;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getHiredate() {
        return hiredate;
    }

    public Integer getStatus() {
        return status;
    }

    public static class Builder {
        private Long id;
        private String employeecode;
        private String fullname;
        private LocalDate dataofbirth;
        private String gender;
        private String address;
        private String phone;
        private String email;
        private LocalDate hiredate;
        private Integer status;

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setEmployeecode(String employeecode) {
            this.employeecode = employeecode;
            return this;
        }

        public Builder setFullname(String fullname) {
            this.fullname = fullname;
            return this;
        }

        public Builder setDataofbirth(LocalDate dataofbirth) {
            this.dataofbirth = dataofbirth;
            return this;
        }

        public Builder setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }

        public Builder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setHiredate(LocalDate hiredate) {
            this.hiredate = hiredate;
            return this;
        }

        public Builder setStatus(Integer status) {
            this.status = status;
            return this;
        }

        public EmployeeSearchBuilder build() {
            return new EmployeeSearchBuilder(this);
        }
    }
}
