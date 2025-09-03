package com.hnr.ez_farms_spring.model;

import java.time.LocalDate;

public class Orders {
    private long id;
    private long inventory_id;
    private long farmer_id;
    private long buyer_id;
    private long items_id;
    private double weight;
    private LocalDate ordered_date;
    private LocalDate est_delivery_date;
    private double order_amount;
    private double discount_applied;
    private double amount_pending;
    private double final_amount;
    private String status;

    private String inventory_name;
    private String buyer_name;
    private String farmer_name;
    private String item_name;

    @Override
    public String toString() {
        return "Orders{" +
                "id=" + id +
                ", inventory_id=" + inventory_id +
                ", farmer_id=" + farmer_id +
                ", buyer_id=" + buyer_id +
                ", items_id=" + items_id +
                ", weight=" + weight +
                ", ordered_date=" + ordered_date +
                ", est_delivery_date=" + est_delivery_date +
                ", order_amount=" + order_amount +
                ", discount_applied=" + discount_applied +
                ", amount_pending=" + amount_pending +
                ", final_amount=" + final_amount +
                ", status='" + status + '\'' +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getInventory_id() {
        return inventory_id;
    }

    public void setInventory_id(long inventory_id) {
        this.inventory_id = inventory_id;
    }

    public long getFarmer_id() {
        return farmer_id;
    }

    public void setFarmer_id(long farmer_id) {
        this.farmer_id = farmer_id;
    }

    public long getBuyer_id() {
        return buyer_id;
    }

    public void setBuyer_id(long buyer_id) {
        this.buyer_id = buyer_id;
    }

    public long getItems_id() {
        return items_id;
    }

    public void setItems_id(long items_id) {
        this.items_id = items_id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LocalDate getOrdered_date() {
        return ordered_date;
    }

    public void setOrdered_date(LocalDate ordered_date) {
        this.ordered_date = ordered_date;
    }

    public LocalDate getEst_delivery_date() {
        return est_delivery_date;
    }

    public void setEst_delivery_date(LocalDate est_delivery_date) {
        this.est_delivery_date = est_delivery_date;
    }

    public double getOrder_amount() {
        return order_amount;
    }

    public void setOrder_amount(double order_amount) {
        this.order_amount = order_amount;
    }

    public double getDiscount_applied() {
        return discount_applied;
    }

    public void setDiscount_applied(double discount_applied) {
        this.discount_applied = discount_applied;
    }

    public double getAmount_pending() {
        return amount_pending;
    }

    public void setAmount_pending(double amount_pending) {
        this.amount_pending = amount_pending;
    }

    public double getFinal_amount() {
        return final_amount;
    }

    public void setFinal_amount(double final_amount) {
        this.final_amount = final_amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Orders(long inventory_id, long farmer_id, long buyer_id, long items_id, double weight, LocalDate ordered_date, LocalDate est_delivery_date, double order_amount, double discount_applied, double amount_pending, double final_amount, String status) {
        this.inventory_id = inventory_id;
        this.farmer_id = farmer_id;
        this.buyer_id = buyer_id;
        this.items_id = items_id;
        this.weight = weight;
        this.ordered_date = ordered_date;
        this.est_delivery_date = est_delivery_date;
        this.order_amount = order_amount;
        this.discount_applied = discount_applied;
        this.amount_pending = amount_pending;
        this.final_amount = final_amount;
        this.status = status;
    }

    public Orders(long id, long inventory_id, long farmer_id, long buyer_id, long items_id, double weight, LocalDate ordered_date, LocalDate est_delivery_date, double order_amount, double discount_applied, double amount_pending, double final_amount, String status) {
        this.id = id;
        this.inventory_id = inventory_id;
        this.farmer_id = farmer_id;
        this.buyer_id = buyer_id;
        this.items_id = items_id;
        this.weight = weight;
        this.ordered_date = ordered_date;
        this.est_delivery_date = est_delivery_date;
        this.order_amount = order_amount;
        this.discount_applied = discount_applied;
        this.amount_pending = amount_pending;
        this.final_amount = final_amount;
        this.status = status;
    }

    public Orders() {

    }

    public Orders(long id) {
        this.id = id;
    }

    public String selectAllQuery(){
        return "SELECT inventory.name AS inventory_name, buyer.name AS buyer_name, farmer.name AS farmer_name,items.name AS item_name, orders.* FROM orders INNER JOIN inventory on inventory.id = orders.inventory_id INNER JOIN buyer on buyer.id = orders.buyer_id INNER JOIN farmer on farmer.id = orders.farmer_id INNER JOIN items on items.id = orders.items_id order by ordered_date desc;";
    }

    public String insertQuery(){
        return "INSERT INTO orders ( inventory_id, farmer_id, buyer_id, items_id, weight, ordered_date, est_delivery_date, order_amount, discount_applied, amount_pending, final_amount, status)VALUES("+this.inventory_id+","+this.farmer_id+","+this.buyer_id+","+this.items_id+","+this.weight+",'"+this.ordered_date+"','"+this.est_delivery_date+"',"+this.order_amount+","+this.discount_applied+","+this.amount_pending+","+this.final_amount+",'"+this.status+"');";
    }//INSERT INTO public.items(	id, name, description, rate_per_kg, category)	VALUES (?, ?, ?, ?, ?);

    public String updateQuery() {

        System.out.println(" id value is ="+id);
        return "UPDATE orders SET  inventory_id=" + this.inventory_id + ", farmer_id=" + this.farmer_id + ", buyer_id=" + this.buyer_id + ", items_id=" + this.items_id + ",weight=" + this.weight + ", ordered_date='" + this.ordered_date + "', est_delivery_date='" + this.est_delivery_date + "', order_amount=" + this.order_amount + ",discount_applied=" + this.discount_applied + ", amount_pending=" + this.amount_pending + ", final_amount=" + this.final_amount + ", status='" + this.status + "'	WHERE id=" + this.id + ";";
    }//UPDATE public.orders	SET id=?, inventory_id=?, farmer_id=?, buyer_id=?, items_id=?, weight=?, ordered_date=?,                                                                                                                        est_delivery_date=?, order_amount=?,                                                                   discount_applied=?, amount_pending=?, final_amount=?, status=?	WHERE <condition>;
    public String deleteQuery(){
        return "DELETE FROM orders WHERE id="+this.id+";";
    }

    public String getInventory_name() {
        return inventory_name;
    }

    public void setInventory_name(String inventory_name) {
        this.inventory_name = inventory_name;
    }

    public String getBuyer_name() {
        return buyer_name;
    }

    public void setBuyer_name(String buyer_name) {
        this.buyer_name = buyer_name;
    }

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
}
