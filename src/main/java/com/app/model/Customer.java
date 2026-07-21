package com.app.model;

/**
 * 顧客情報を保持するモデルクラス (Customer Model Class)
 */
public class Customer {
    private int id;
    private String name;
    private String email;
    private String phone;
    private int age;
    private String membershipType; // 会員種別 (Regular, Gold, Platinum)

    public Customer(int id, String name, String email, String phone, int age, String membershipType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.membershipType = membershipType;
    }

    // --- Getter and Setter ---
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public int getAge() { return age; }
    public String getMembershipType() { return membershipType; }

    @Override
    public String toString() {
        return String.format("ID: %-2d | 名前: %-15s | 年齢: %-2d | 会員: %-8s | Email: %-20s | TEL: %s",
                id, name, age, membershipType, email, phone);
    }
}