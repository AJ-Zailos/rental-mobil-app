package com.rentalmobil.model;

public abstract class Person {
    // Encapsulation: Atribut private/protected
    protected int id;
    protected String fullName;
    protected String phone;

    public Person(int id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
    }

    // Abstract method yang wajib di-override
    public abstract String getRoleInfo();

    public String getFullName() { return fullName; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPhone() { return phone; }
}