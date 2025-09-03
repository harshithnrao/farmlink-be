package com.hnr.ez_farms_spring.model;

public class Items {
    private long id;
    private String name;
    private String description;
    private double rate_per_kg;
    private String category;

    @Override
    public String toString() {
        return "Items{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", rate_per_kg=" + rate_per_kg +
                ", category='" + category + '\'' +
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getRate_per_kg() {
        return rate_per_kg;
    }

    public void setRate_per_kg(double rate_per_kg) {
        this.rate_per_kg = rate_per_kg;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Items(String name, String description, double rate_per_kg, String category) {
        this.name = name;
        this.description = description;
        this.rate_per_kg = rate_per_kg;
        this.category = category;
    }

    public Items(long id, String name, String description, double rate_per_kg, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.rate_per_kg = rate_per_kg;
        this.category = category;
    }

    public Items() {
    }

    public Items(long id) {
        this.id = id;
    }

    public String selectAllQuery(){
        return "SELECT * FROM items order by id;";
    }

    public String insertQuery(){
        return "INSERT INTO items (name, description,rate_per_kg,category)VALUES('"+this.name+"','"+this.description+"',"+this.rate_per_kg+",'"+this.category+"');";
    }//INSERT INTO public.items(	id, name, description, rate_per_kg, category)	VALUES (?, ?, ?, ?, ?);

    public String updateQuery() {
        return "UPDATE items SET  name='" + this.name + "', description='" + this.description + "', rate_per_kg=" + this.rate_per_kg + ", category='" + this.category + "'	WHERE id=" + this.id + ";";
    }//UPDATE public.items	SET id=?, name=?, description=?, rate_per_kg=?, category=?	WHERE <condition>;
    public String deleteQuery(){
        return "DELETE FROM items WHERE id="+this.id+";";
    }
}
