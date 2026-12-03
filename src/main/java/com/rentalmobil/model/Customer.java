package com.rentalmobil.model;

public class Customer extends Person {
    private String nik;
    private String email;

    public Customer(int id, String fullName, String phone, String nik, String email) {
        super(id, fullName, phone);
        this.nik = nik;
        this.email = email;
    }

    @Override
    public String getRoleInfo() {
        return "Customer: " + fullName + " (NIK: " + nik + ")";
    }
    
    // Getter
    public String getNik() { return nik; }
    public String getEmail() { return email; }
}