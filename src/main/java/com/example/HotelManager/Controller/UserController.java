package com.example.HotelManager.Controller;

import com.example.HotelManager.Entity.Customer;
import com.example.HotelManager.Service.CustomerService;
import com.example.HotelManager.Service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("api/hotel")
public class UserController {

    private CustomerService customerService;
    private PaymentService paymentService;

    public UserController(CustomerService customerService, PaymentService paymentService){
        this.customerService=customerService;
        this.paymentService=paymentService;
    }


    @PostMapping("")
    public void createCustomer(Customer customer) {
        customerService.service(customer);
    }

    //If pay button is clicked
    public ResponseEntity<String> paymentStatus(Customer customer){
        return ResponseEntity.ok(paymentService.pay(customer));
    }
}
