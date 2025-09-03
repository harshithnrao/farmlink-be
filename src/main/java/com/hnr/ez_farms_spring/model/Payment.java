package com.hnr.ez_farms_spring.model;

import java.time.LocalDate;

public class Payment {
   private long id;
    private long order_id;
    private long farmer_id;
    private long buyer_id;
    private String method;
    private LocalDate payment_date;
    private double order_amount;
    private double final_amount;
    private double payment_amount;

    public Payment(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", order_id=" + order_id +
                ", farmer_id=" + farmer_id +
                ", buyer_id=" + buyer_id +
                ", method='" + method + '\'' +
                ", payment_date=" + payment_date +
                ", order_amount=" + order_amount +
                ", final_amount=" + final_amount +
                ", payment_amount=" + payment_amount +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getOrder_id() {
        return order_id;
    }

    public void setOrder_id(long order_id) {
        this.order_id = order_id;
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

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public LocalDate getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(LocalDate payment_date) {
        this.payment_date = payment_date;
    }

    public double getOrder_amount() {
        return order_amount;
    }

    public void setOrder_amount(double order_amount) {
        this.order_amount = order_amount;
    }

    public double getFinal_amount() {
        return final_amount;
    }

    public void setFinal_amount(double final_amount) {
        this.final_amount = final_amount;
    }

    public double getPayment_amount() {
        return payment_amount;
    }

    public void setPayment_amount(double payment_amount) {
        this.payment_amount = payment_amount;
    }

    public Payment(long order_id, long farmer_id, long buyer_id, String method, LocalDate payment_date, double order_amount, double final_amount, double payment_amount) {
        this.order_id = order_id;
        this.farmer_id = farmer_id;
        this.buyer_id = buyer_id;
        this.method = method;
        this.payment_date = payment_date;
        this.order_amount = order_amount;
        this.final_amount = final_amount;
        this.payment_amount = payment_amount;
    }

    public Payment(long id, long order_id, long farmer_id, long buyer_id, String method, LocalDate payment_date, double order_amount, double final_amount, double payment_amount) {
        this.id = id;
        this.order_id = order_id;
        this.farmer_id = farmer_id;
        this.buyer_id = buyer_id;
        this.method = method;
        this.payment_date = payment_date;
        this.order_amount = order_amount;
        this.final_amount = final_amount;
        this.payment_amount = payment_amount;
    }

    public Payment() {
    }
    public String selectAllQuery(){
        return "select * from payments;";
    }

    public String insertQuery(){
        return "INSERT INTO payments (order_id, farmer_id, buyer_id, method, payment_date, order_amount, final_amount, payment_amount)VALUES("+this.order_id+","+this.farmer_id+","+this.buyer_id+",'"+this.method+"','"+this.payment_date+"',"+this.order_amount+","+this.final_amount+","+this.payment_amount+");";
    }

    public String updateQuery() {
        return "UPDATE payments SET  order_id=" + this.order_id + ", farmer_id=" + this.farmer_id + ", buyer_id=" + this.buyer_id + ", method='" + this.method + "', payment_date='" + this.payment_date + "', order_amount=" + this.order_amount + ",final_amount=" + this.final_amount + ", payment_amount=" + this.payment_amount + " WHERE id=" + this.id + ";";
    }

    public String deleteQuery(){
        System.out.println("Deleting payment with id: " + this.id);

        return "DELETE FROM payments WHERE id="+this.id+";";
    }
}