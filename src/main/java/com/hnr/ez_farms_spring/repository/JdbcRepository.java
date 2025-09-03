package com.hnr.ez_farms_spring.repository;
import java.util.List;

public interface JdbcRepository {
    int save(String query);

    int update(String query);

    Object findById(Long id);

    int deleteById(String query);

    List<Object> findAll(String query, String className);

}
