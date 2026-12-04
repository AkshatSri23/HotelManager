package com.example.HotelManager.Controller;

import com.example.HotelManager.Entity.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("api/hotel")
public class UserController {

    public UserController(){

    }


    @PostMapping("")
    public void createCustomer(Customer customer) {
        customerService.service(customer);

    }

    //If pay button is clicked
    public ResponseEntity<String> paymentStatus(){
        return ResponseEntity.ok(paymentService.pay());
    }
}
