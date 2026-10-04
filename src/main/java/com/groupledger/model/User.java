package com.groupledger.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String passwordHash;
    private String role;

    public User(int id, String name, String email, String passwordHash, String role){
        this.id = id;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        //the this keyword refers to the variable itself
    }

    public int getId(){
        return id;
    }
    public String getEmail(){
        return email;
    }
    public String getpasswordHash(){
        return passwordHash;
    }
    public String getRole(){
        return role;
    }
    public String getName(){
        return name;
    }
}
