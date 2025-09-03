package com.hnr.ez_farms_spring.controller;

import com.hnr.ez_farms_spring.model.*;
import com.hnr.ez_farms_spring.repository.JdbcRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api/testing")
public class TestingController {
    @Autowired
    JdbcRepository jdbcRepository;


    @GetMapping()
    public ResponseEntity<List<Object>> getAllInventory() {
        try {
            List<Object> inventory = new ArrayList<Object>();
            inventory = jdbcRepository.findAll(new Feedback().selectAllQuery(), "inventory");

            if (inventory.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping()
    public ResponseEntity<Inventory> insertInventory(@RequestBody Inventory inventory) {
        try {
            System.out.println("inserting farmer data");
            System.out.println(inventory.insertQuery());
            int recordCount = jdbcRepository.save(inventory.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable("id") long id, @RequestBody Inventory inventory) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating farmer data");
            System.out.println(inventory.updateQuery());
            int recordCount = jdbcRepository.save(inventory.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Inventory> deleteInventory(@PathVariable("id") int id) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete farmer data");
            Inventory inventory = new Inventory(id);
            System.out.println(inventory.deleteQuery());
            int recordCount = jdbcRepository.save(inventory.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
