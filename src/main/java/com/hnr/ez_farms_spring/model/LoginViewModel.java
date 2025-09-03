package com.hnr.ez_farms_spring.model;

public class LoginViewModel {
    private long id;
    private String name;
    private String email;
    private String password;
    private String address;

    private String user_type;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }

    public LoginViewModel(long id, String name, String email, String password, String address, String user_type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.user_type = user_type;
    }

    public LoginViewModel(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public LoginViewModel() {
    }

    public String consolidatedLoginQuery(){
        return "SELECT * FROM consolidated_users WHERE  email='"+this.email+"' AND password='"+this.password+"';";
    }
    public String selectAllQuery(){
        return "SELECT * FROM consolidated_users order by id,user_type;";
    }
}
