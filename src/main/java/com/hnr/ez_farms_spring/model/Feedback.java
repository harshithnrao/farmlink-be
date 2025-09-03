package com.hnr.ez_farms_spring.model;

public class Feedback {
    private long id;
    private long order_id;
    private long rating;

    public Feedback(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "id=" + id +
                ", order_id=" + order_id +
                ", rating=" + rating +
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

    public long getRating() {
        return rating;
    }

    public void setRating(long rating) {
        this.rating = rating;
    }

    public Feedback(long order_id, long rating) {
        this.order_id = order_id;
        this.rating = rating;
    }

    public Feedback(long id, long order_id, long rating) {
        this.id = id;
        this.order_id = order_id;
        this.rating = rating;
    }

    public Feedback() {
    }
    public String selectAllQuery(){
        return "SELECT * FROM feedback;";
    }

    public String insertQuery(){
        return "INSERT INTO feedback (order_id, rating)VALUES("+this.order_id+","+this.rating+");";
    }//INSERT INTO public.feedback(	id, order_id, rating)	VALUES (?, ?, ?);

    public String updateQuery() {
        return "UPDATE feedback SET  order_id='" + this.order_id + "', rating='" + this.rating + "'	WHERE id='" + this.id + "';";
    }//UPDATE public.feedback SET id=?, order_id=?, rating=?	WHERE <condition>;
    public String deleteQuery(){
        return "DELETE FROM feedback WHERE id="+this.id+";";
    }//DELETE FROM public.discount	WHERE <condition>;
}
