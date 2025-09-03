package com.hnr.ez_farms_spring.model;

public class Inventory {
    private long id;
    private long farmer_id;
    private long item_id;
    private double weight;
    private double remaining_weight;
    private double final_rate_per_kg;
    private String name;

    private String farmer_name;
    private String item_name;

    public String getFarmer_name() {
        return farmer_name;
    }

    public void setFarmer_name(String farmer_name) {
        this.farmer_name = farmer_name;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public Inventory(long id, long farmer_id, long item_id, double weight, double remaining_weight, double final_rate_per_kg, String name) {
        this.id = id;
        this.farmer_id = farmer_id;
        this.item_id = item_id;
        this.weight = weight;
        this.remaining_weight = remaining_weight;
        this.final_rate_per_kg = final_rate_per_kg;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "id=" + id +
                ", farmer_id=" + farmer_id +
                ", item_id=" + item_id +
                ", weight=" + weight +
                ", remaining_weight=" + remaining_weight +
                ", final_rate_per_kg=" + final_rate_per_kg +
                ", name='" + name + '\'' +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getFarmer_id() {
        return farmer_id;
    }

    public void setFarmer_id(long farmer_id) {
        this.farmer_id = farmer_id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getRemaining_weight() {
        return remaining_weight;
    }

    public void setRemaining_weight(double remaining_weight) {
        this.remaining_weight = remaining_weight;
    }

    public double getFinal_rate_per_kg() {
        return final_rate_per_kg;
    }

    public void setFinal_rate_per_kg(double final_rate_per_kg) {
        this.final_rate_per_kg = final_rate_per_kg;
    }

    public Inventory(long farmer_id, long item_id, double weight, double remaining_weight, double final_rate_per_kg) {
        this.farmer_id = farmer_id;
        this.item_id = item_id;
        this.weight = weight;
        this.remaining_weight = remaining_weight;
        this.final_rate_per_kg = final_rate_per_kg;
    }

    public Inventory(long id, long farmer_id, long item_id, double weight, double remaining_weight, double final_rate_per_kg) {
        this.id = id;
        this.farmer_id = farmer_id;
        this.item_id = item_id;
        this.weight = weight;
        this.remaining_weight = remaining_weight;
        this.final_rate_per_kg = final_rate_per_kg;
    }

    public Inventory(long id) {
        this.id = id;
    }

    public Inventory() {
    }

    public long getItem_id() {
        return item_id;
    }

    public void setItem_id(long item_id) {
        this.item_id = item_id;
    }

    public String selectAllQuery(){

        return "SELECT farmer.name AS farmer_name, items.name AS item_name,inventory.* FROM inventory INNER JOIN farmer ON farmer.id = inventory.farmer_id INNER JOIN items ON items.id = inventory.item_id order by id;";
    }

    public String insertQuery(){
        return "INSERT INTO inventory (farmer_id, item_id,weight,remaining_weight,final_rate_per_kg,name)VALUES("+this.farmer_id+","+this.item_id+","+this.weight+","+this.remaining_weight+","+this.final_rate_per_kg+",'"+this.name+"');";
    }//INSERT INTO public.inventory(	id, farmer_id, item_id, weight, remaining_weight, final_rate_per_kg)	VALUES (?, ?, ?, ?, ?, ?);

    public String updateQuery() {
        return "UPDATE inventory SET  farmer_id='" + this.farmer_id + "', item_id='" + this.item_id + "', weight='" + this.weight + "', remaining_weight='" + this.remaining_weight + "', final_rate_per_kg='" + this.final_rate_per_kg + "',name='"+this.name+"'	WHERE id='" + this.id + "';";
    }//UPDATE public.inventory	SET id=?, farmer_id=?, item_id=?, weight=?, remaining_weight=?, final_rate_per_kg=?	WHERE <condition>;
    public String deleteQuery(){
        return "DELETE FROM inventory WHERE id="+this.id+";";
    }
}
