package com.giftwise.model;
public class User {
    private final int id;
    private final String fullName, email, role, status;
    public User(int id,String fullName,String email,String role,String status) {
        this.id=id; this.fullName=fullName; this.email=email; this.role=role; this.status=status;
    }
    public int getId(){return id;}
    public String getFullName(){return fullName;}
    public String getEmail(){return email;}
    public String getRole(){return role;}
    public String getStatus(){return status;}
}
