package com.scn.ns.kafka;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EmployeeCreatedEvent {
    @JsonAlias({"employeeId", "employee_id", "id"})
    private String employeeId;
    @JsonAlias({"fullName", "name", "employeeName"})
    private String fullName;
    @JsonAlias({"department", "departmentName", "dept"})
    private String department;
    @JsonAlias({"departmentId", "department_id"})
    private String departmentId;

    public EmployeeCreatedEvent() {
    }

    public EmployeeCreatedEvent(String employeeId, String fullName, String department) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
}