package com.rentalmobil.model;

public class Employee extends Person {
    private int branchId;
    private String position;

    public Employee(int id, String fullName, String phone, int branchId, String position) {
        super(id, fullName, phone);
        this.branchId = branchId;
        this.position = position;
    }

    @Override
    public String getRoleInfo() {
        return "Employee: " + fullName + " - " + position;
    }

    // Getter
    public int getBranchId() { return branchId; }
    public String getPosition() { return position; }
}