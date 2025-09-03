package com.hnr.ez_farms_spring.controller;


import com.hnr.ez_farms_spring.model.*;
import com.hnr.ez_farms_spring.repository.JdbcRepository;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class JdbcController {

    @Autowired
    JdbcRepository jdbcRepository;

    //buyer api
    @GetMapping("/buyer")
    public ResponseEntity<List<Object>> getAllBuyer() {
        try {
            List<Object> buyers = new ArrayList<Object>();
            buyers = jdbcRepository.findAll(new Buyer().selectAllQuery(), "buyer");

            if (buyers.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(buyers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/buyer")
    public ResponseEntity<Buyer> insertBuyer(@RequestBody Buyer buyer) {
        try {
            System.out.println("inserting buyer data");
            System.out.println(buyer.insertQuery());
            int recordCount = jdbcRepository.save(buyer.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(buyer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/buyer/{id}")
    public ResponseEntity<Buyer> updateBuyer(@PathVariable("id") long id, @RequestBody Buyer buyer) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating buyer data");
            buyer.setId(id);
            System.out.println(buyer.updateQuery());
            int recordCount = jdbcRepository.save(buyer.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(buyer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/buyer/{id}")
    public ResponseEntity<Buyer> deleteBuyer(@PathVariable("id") int id) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete buyer data");
            Buyer buyer = new Buyer(id);
            System.out.println(buyer.deleteQuery());
            int recordCount = jdbcRepository.save(buyer.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(buyer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //discount api
    @GetMapping("/discount")
    public ResponseEntity<List<Object>> getAllDiscount() {
        try {
            List<Object> discounts = new ArrayList<Object>();
            discounts = jdbcRepository.findAll(new Discount().selectAllQuery(), "discount");

            if (discounts.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(discounts, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/discount")
    public ResponseEntity<Discount> insertDiscount(@RequestBody Discount discount) {
        try {
            System.out.println("inserting discount data");
            System.out.println(discount.insertQuery());
            int recordCount = jdbcRepository.save(discount.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(discount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/discount/{id}")
    public ResponseEntity<Discount> updateDiscount(@PathVariable("id") long id, @RequestBody Discount discount) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating discount data");
            discount.setId(id);
            System.out.println(discount.updateQuery());
            int recordCount = jdbcRepository.save(discount.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(discount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/discount/{id}")
    public ResponseEntity<Discount> deleteDiscount(@PathVariable("id") int id) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete discount data");
            Discount discount = new Discount(id);
            System.out.println(discount.deleteQuery());
            int recordCount = jdbcRepository.save(discount.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(discount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    //farmer api

    @GetMapping("/farmer")
    public ResponseEntity<List<Object>> getAllFarmer() {
        try {
            List<Object> farmers = new ArrayList<Object>();
            farmers = jdbcRepository.findAll(new Farmer().selectAllQuery(), "farmer");

            if (farmers.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(farmers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/farmer")
    public ResponseEntity<Farmer> insertFarmer(@RequestBody Farmer farmer) {
        try {
            System.out.println("inserting farmer data");
            System.out.println(farmer.insertQuery());
            int recordCount = jdbcRepository.save(farmer.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(farmer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/farmer/{id}")
    public ResponseEntity<Farmer> updateFarmer(@PathVariable("id") long id, @RequestBody Farmer farmer) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating farmer data");
            farmer.setId(id);
            System.out.println(farmer.updateQuery());
            int recordCount = jdbcRepository.save(farmer.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(farmer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/farmer/{id}")
    public ResponseEntity<Farmer> deleteFarmer(@PathVariable("id") int id) {
        try {
            if (id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete farmer data");
            Farmer farmer = new Farmer(id);
            System.out.println(farmer.deleteQuery());
            int recordCount = jdbcRepository.save(farmer.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(farmer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    //feedback api


    @GetMapping("/feedback")
    public ResponseEntity<List<Object>> getAllFeedback() {
        try {
            List<Object> feedbacks = new ArrayList<Object>();
            feedbacks = jdbcRepository.findAll(new Feedback().selectAllQuery(), "feedback");

            if (feedbacks.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(feedbacks, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/feedback")
    public ResponseEntity<Feedback> insertFeedback(@RequestBody Feedback feedback) {
        try {
            System.out.println("inserting feedback data");
            System.out.println(feedback.insertQuery());
            int recordCount = jdbcRepository.save(feedback.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(feedback, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/feedback/{id}")
    public ResponseEntity<Feedback> updateFeedback(@PathVariable("id") long id, @RequestBody Feedback feedback) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating feedback data");
            feedback.setId(id);
            System.out.println(feedback.updateQuery());
            int recordCount = jdbcRepository.save(feedback.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(feedback, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/feedback/{id}")
    public ResponseEntity<Feedback> deleteFeedback(@PathVariable("id") long id) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete feedback data");
            Feedback feedback = new Feedback(id);
            System.out.println(feedback.deleteQuery());
            int recordCount = jdbcRepository.save(feedback.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(feedback, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
//inventory api

    @GetMapping("/inventory")
    public ResponseEntity<List<Object>> getAllInventory() {
        try {
            List<Object> inventory = new ArrayList<Object>();
            System.out.println("getting payment data");
            System.out.println(new Inventory().selectAllQuery());
            inventory = jdbcRepository.findAll(new Inventory().selectAllQuery(), "inventory");

            if (inventory.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/inventory")
    public ResponseEntity<Inventory> insertInventory(@RequestBody Inventory inventory) {
        try {
            System.out.println("inserting inventory data");
            System.out.println(inventory.insertQuery());
            int recordCount = jdbcRepository.save(inventory.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/inventory/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable("id") long id, @RequestBody Inventory inventory) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating inventory data");
            inventory.setId(id);
            System.out.println(inventory.updateQuery());
            int recordCount = jdbcRepository.save(inventory.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/inventory/{id}")
    public ResponseEntity<Inventory> deleteInventory(@PathVariable("id") int id) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete inventory data");
            Inventory inventory = new Inventory(id);
            System.out.println(inventory.deleteQuery());
            int recordCount = jdbcRepository.save(inventory.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(inventory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //items api

    @GetMapping("/items")
    public ResponseEntity<List<Object>> getAllItems() {
        try {
            List<Object> item = new ArrayList<Object>();
            System.out.println("getting payment data");
            System.out.println(new Items().selectAllQuery());
            item = jdbcRepository.findAll(new Items().selectAllQuery(), "items");

            if (item.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(item, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/items")
    public ResponseEntity<Items> insertItems(@RequestBody Items item) {
        try {
            System.out.println("inserting items data");
            System.out.println(item.insertQuery());
            int recordCount = jdbcRepository.save(item.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(item, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<Items> updateItems(@PathVariable("id") long id, @RequestBody Items item) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating items data");
            item.setId(id);
            System.out.println(item.updateQuery());
            int recordCount = jdbcRepository.save(item.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(item, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Items> deleteItems(@PathVariable("id") int id) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete items data");
            Items item = new Items(id);
            System.out.println(item.deleteQuery());
            int recordCount = jdbcRepository.save(item.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(item, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //orders api

    @GetMapping("/orders")
    public ResponseEntity<List<Object>> getAllOrders() {
        try {
            List<Object> order = new ArrayList<Object>();
            order = jdbcRepository.findAll(new Orders().selectAllQuery(), "orders");
            System.out.println("getting payment data");
            System.out.println(new Orders().selectAllQuery());
            if (order.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/orders")
    public ResponseEntity<Orders> insertOrders(@RequestBody Orders order) {
        try {
            System.out.println("inserting orders data");
            System.out.println(order.insertQuery());
            int recordCount = jdbcRepository.save(order.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/orders/{id}")
    public ResponseEntity<Orders> updateOrders(@PathVariable("id") long id, @RequestBody Orders order) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("updating orders data");
            order.setId(id);
            System.out.println(order.updateQuery());

            System.out.println(order.getId());
            int recordCount = jdbcRepository.save(order.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/orders/{id}")
    public ResponseEntity<Orders> deleteOrders(@PathVariable("id") int id) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            System.out.println("delete orders data");
            Orders order = new Orders(id);
            System.out.println(order.deleteQuery());
            int recordCount = jdbcRepository.save(order.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //payment api

    @GetMapping("/payment")
    public ResponseEntity<List<Object>> getAllPayment() {
        try {
            List<Object> payment = new ArrayList<Object>();
            System.out.println("getting payment data");
            System.out.println(new Payment().selectAllQuery());
            payment = jdbcRepository.findAll(new Payment().selectAllQuery(),"payments");

            if (payment.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("/payment")
    public ResponseEntity<Payment> insertPayment(@RequestBody Payment payment) {
        try {
            System.out.println("inserting payment data");
            System.out.println(payment.insertQuery());
            int recordCount = jdbcRepository.save(payment.insertQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/payment/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable("id") long id, @RequestBody Payment payment) {
        try {
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            if (id == 0) {
                System.out.println("0 is being taken again");
            }
            payment.setId(id);
            System.out.println("updating payment data");
            System.out.println(payment.updateQuery());
            System.out.println("printing id values");

            System.out.println(id);
            System.out.println(payment.getId());

            int recordCount = jdbcRepository.save(payment.updateQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/payment/{id}")
    public ResponseEntity<Payment> deletePayment(@PathVariable("id") long id) {
        try {
            if (id == 0) {
                System.out.println("0 is being taken again");
            }
            if(id < 1) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            System.out.println("delete payment data");
            Payment payment = new Payment(id);
            System.out.println("printing id values");

            System.out.println(id);
            System.out.println(payment.getId());

            System.out.println(payment.deleteQuery());
            int recordCount = jdbcRepository.save(payment.deleteQuery());
            System.out.println(recordCount);
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //custom queries api

    @PostMapping("/login")
    public ResponseEntity<List<Object>> loginUser(@RequestBody LoginViewModel loginViewModel) {
        try {
            System.out.println("user login");
            System.out.println(loginViewModel.consolidatedLoginQuery());
            List<Object> recordCount = jdbcRepository.findAll(loginViewModel.consolidatedLoginQuery(),"loginViewModel");
            System.out.println(recordCount);
            return new ResponseEntity<>(recordCount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/statusAndCount")
    public ResponseEntity<List<Object>> getTotalStatusAndCount() {
        try {
            List<Object> statusCount = new ArrayList<Object>();
            statusCount = jdbcRepository.findAll(new DashboardModel().statusAndCount(), "dashboardModel");
            System.out.println(statusCount);

            if (statusCount.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(statusCount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/totalUserCount")
    public ResponseEntity<List<Object>> getTotalUserCount() {
        try {
            List<Object> usersCount = new ArrayList<Object>();
            usersCount = jdbcRepository.findAll(new DashboardModel().userCount(), "dashboardModel");
            System.out.println(usersCount);

            if (usersCount.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(usersCount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/monthlyOrders")
    public ResponseEntity<List<Object>> getTotalMonthlyOrders() {
        try {
            List<Object> monthlyOrders = new ArrayList<Object>();
            monthlyOrders = jdbcRepository.findAll(new DashboardModel().monthlyOrders(), "dashboardModel");
            System.out.println(monthlyOrders);

            if (monthlyOrders.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(monthlyOrders, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/allusers")
    public ResponseEntity<List<Object>> getAllUsers() {
        try {
            List<Object> allUsers = new ArrayList<Object>();
            allUsers = jdbcRepository.findAll(new LoginViewModel().selectAllQuery(), "loginViewModel");
            System.out.println(allUsers);

            if (allUsers.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(allUsers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
