package com.hnr.ez_farms_spring.model;

public class Farmer {
    private long id;
    private String name;
    private String email;
    private String password;
    private String address;

    public Farmer() {
    }

    public Farmer(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Farmer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", address='" + address + '\'' +
                '}';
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

    public Farmer(String name, String email, String password, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    public Farmer(long id, String name, String email, String password, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    public String selectAllQuery()
    {
        return "SELECT * FROM farmer;";
    }

    public String insertQuery(){
        return "INSERT INTO farmer (name, email, password, address)VALUES('"+this.name+"','"+this.email+"','"+this.password+"','"+this.address+"');";
    }

    public String updateQuery(){
        return "UPDATE farmer SET  name='"+this.name+"', email='"+this.email+"', password='"+this.password+"', address='"+this.address+"'	WHERE id='"+this.id+"';";
    }

    public String deleteQuery(){
        return "DELETE FROM farmer WHERE id="+this.id+";";
    }
}
