package com.hnr.ez_farms_spring.repository;

import com.hnr.ez_farms_spring.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class EzFarmsRepositoryImpl implements JdbcRepository{
    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Override
    public int save(String query) {
        return jdbcTemplate.update(query);
    }

    @Override
    public  int update(String query) {
        return jdbcTemplate.update(query);
    }

    @Override
    public Object findById(Long id) {
        return null;
    }

    @Override
    public int deleteById(String query) {
        return jdbcTemplate.update(query);
    }


    public List<Object> findAll(String query, String className) {
        return switch (className) {
            case "buyer" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Buyer.class)));
            case "discount" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Discount.class)));
            case "farmer" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Farmer.class)));
            case "feedback" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Feedback.class)));
            case "inventory" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Inventory.class)));
            case "items" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Items.class)));
            case "orders" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Orders.class)));
            case "payments" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(Payment.class)));
            case "loginViewModel" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(LoginViewModel.class)));
            case "dashboardModel" ->
                    new ArrayList<Object>(jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(DashboardModel.class)));
            default -> new ArrayList<Object>();
        };
    }
}

