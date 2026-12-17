
package com.ems.model;

import java.sql.Date;

public class Employee {

    private int employeeId;
    private int userId;
    private String employeeName;
    private String email;
    private String department;
    private String designation;
    private double salary;
    private String contact;
    private String address;
    private Date joiningDate;

    public Employee() {

    }

    public Employee(int employeeId, int userId,
            String employeeName, String email,
            String department, String designation,
            double salary, String contact,
            String address, Date joiningDate) {

        this.employeeId = employeeId;
        this.userId = userId;
        this.employeeName = employeeName;
        this.email = email;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.contact = contact;
        this.address = address;
        this.joiningDate = joiningDate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }
}
