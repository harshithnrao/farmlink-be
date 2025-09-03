package com.hnr.ez_farms_spring.model;

public class DashboardModel {

    private int currmonth;
    private int lastmonth;

    private int user_count;
    private String user_type;

    private String order_status;

    private int order_status_count;

    public DashboardModel(String order_status, int order_status_count) {
        this.order_status = order_status;
        this.order_status_count = order_status_count;
    }

    public DashboardModel(int user_count, String user_type) {
        this.user_count = user_count;
        this.user_type = user_type;
    }

    public DashboardModel(int currmonth, int lastmonth) {
        this.currmonth = currmonth;
        this.lastmonth = lastmonth;
    }

    public DashboardModel() {
    }

    public DashboardModel(int currmonth, int lastmonth, int user_count, String user_type, String order_status, int order_status_count) {
        this.currmonth = currmonth;
        this.lastmonth = lastmonth;
        this.user_count = user_count;
        this.user_type = user_type;
        this.order_status = order_status;
        this.order_status_count = order_status_count;
    }

    public int getCurrmonth() {
        return currmonth;
    }

    public void setCurrmonth(int currmonth) {
        this.currmonth = currmonth;
    }

    public int getLastmonth() {
        return lastmonth;
    }

    public void setLastmonth(int lastmonth) {
        this.lastmonth = lastmonth;
    }

    public int getUser_count() {
        return user_count;
    }

    public void setUser_count(int user_count) {
        this.user_count = user_count;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }

    public String getOrder_status() {
        return order_status;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    public int getOrder_status_count() {
        return order_status_count;
    }

    public void setOrder_status_count(int order_status_count) {
        this.order_status_count = order_status_count;
    }
    public String userCount(){
        return "select count(user_type) as user_count,user_type from consolidated_users group by user_type;";
    }
    public String statusAndCount(){
        return "select status as order_status, count(status) as order_status_count from orders group by status;";
    }
    public String monthlyOrders(){
        return "SELECT (SELECT COUNT(*) FROM orders WHERE DATE_TRUNC('month', \"ordered_date\") = DATE_TRUNC('month', CURRENT_DATE)) AS currMonth,(SELECT COUNT(*) FROM orders WHERE DATE_TRUNC('month', \"ordered_date\") = DATE_TRUNC('month', CURRENT_DATE - INTERVAL '1 month')) AS lastMonth;";
    }

}
