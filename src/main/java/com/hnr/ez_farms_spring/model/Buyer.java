package com.hnr.ez_farms_spring.model;

public class Buyer {
    private long id;
    private String name;
    private String email;
    private String password;
    private String address;

    public Buyer() {
    }

    public Buyer(long id, String name, String email, String password, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    public Buyer(String name, String email, String password, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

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

    @Override
    public String toString() {
        return "Buyer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public Buyer(long id) {
        this.id = id;
    }

    public String selectAllQuery()
    {
        return "SELECT * FROM buyer;";
    }

    public String insertQuery(){
        return "INSERT INTO buyer (name, email, password, address)VALUES('"+this.name+"','"+this.email+"','"+this.password+"','"+this.address+"');";
    }

    public String updateQuery(){
        return "UPDATE buyer SET  name='"+this.name+"', email='"+this.email+"', password='"+this.password+"', address='"+this.address+"'	WHERE id='"+this.id+"';";
    }

    public String deleteQuery(){
        return "DELETE FROM buyer WHERE id="+this.id+";";
    }
}
