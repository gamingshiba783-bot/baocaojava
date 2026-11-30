package com.javaweb.repository.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employee")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "EmployeeCode")
    private String employeecode;

    @Column(name = "FullName")
    private String fullname;

    @Column(name = "DateOfBirth")
    private LocalDate dataofbirth;

    @Column(name = "Gender")
    private String gender;

    @Column(name = "Address")
    private String address;

    @Column(name = "Phone")
    private String phone;

    @Column(name = "Email")
    private String email;

    @Column(name = "HireDate")
    private LocalDate hiredate;

    @Column(name = "Status")
    private Integer status;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    private List<LoanEntity> loans = new ArrayList<>();

    @OneToMany(mappedBy = "returnedBy", fetch = FetchType.LAZY)
    private List<LoandetailEntity> returnedDetails = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RoleID", nullable = false)
    private RoleEntity role;
    @Column(name = "Password")
    private String password;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmployeecode() {
        return employeecode;
    }

    public void setEmployeecode(String employeecode) {
        this.employeecode = employeecode;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public LocalDate getDataofbirth() {
        return dataofbirth;
    }

    public void setDataofbirth(LocalDate dataofbirth) {
        this.dataofbirth = dataofbirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getHiredate() {
        return hiredate;
    }

    public void setHiredate(LocalDate hiredate) {
        this.hiredate = hiredate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public List<LoanEntity> getLoans() {
        return loans;
    }

    public void setLoans(List<LoanEntity> loans) {
        this.loans = loans;
    }

    public List<LoandetailEntity> getReturnedDetails() {
        return returnedDetails;
    }

    public void setReturnedDetails(List<LoandetailEntity> returnedDetails) {
        this.returnedDetails = returnedDetails;
    }
}