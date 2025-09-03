package com.hnr.ez_farms_spring.model;

public class Discount {
    private long id;
    private long buyer_id;

    private long order_count;
    private double discount_percent;

    public Discount(long id) {
        this.id = id;
    }

    public Discount() {
    }

    @Override
    public String toString() {
        return "Discount{" +
                "id=" + id +
                ", buyer_id=" + buyer_id +
                ", order_count=" + order_count +
                ", discount_percent=" + discount_percent +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getBuyer_id() {
        return buyer_id;
    }

    public void setBuyer_id(long buyer_id) {
        this.buyer_id = buyer_id;
    }

    public long getOrder_count() {
        return order_count;
    }

    public void setOrder_count(long order_count) {
        this.order_count = order_count;
    }

    public double getDiscount_percent() {
        return discount_percent;
    }

    public void setDiscount_percent(double discount_percent) {
        this.discount_percent = discount_percent;
    }

    public Discount(long buyer_id, long order_count, double discount_percent) {
        this.buyer_id = buyer_id;
        this.order_count = order_count;
        this.discount_percent = discount_percent;
    }

    public Discount(long id, long buyer_id, long order_count, double discount_percent) {
        this.id = id;
        this.buyer_id = buyer_id;
        this.order_count = order_count;
        this.discount_percent = discount_percent;
    }

    public String selectAllQuery()
    {
        return "SELECT * FROM discount;";
    }

    public String insertQuery(){
        return "INSERT INTO discount ( buyer_id, order_count, discount_percent)VALUES("+this.buyer_id+","+this.order_count+","+this.discount_percent+");";
    }//INSERT INTO public.discount(	id, buyer_id, order_count, discount_percent)	VALUES (?, ?, ?, ?);

    public String updateQuery(){
        return "UPDATE discount SET  buyer_id='"+this.buyer_id+"', order_count='"+this.order_count+"', discount_percent='"+this.discount_percent+"'	WHERE id='"+this.id+"';";
    }//UPDATE public.discount	SET id=?, buyer_id=?, order_count=?, discount_percent=?	WHERE <condition>;

    public String deleteQuery(){
        return "DELETE FROM discount WHERE id="+this.id+";";
    }//DELETE FROM public.discount	WHERE <condition>;
}
