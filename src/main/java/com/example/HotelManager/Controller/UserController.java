package com.example.HotelManager.Controller;

import com.example.HotelManager.Entity.Customer;
import com.example.HotelManager.Service.CustomerService;
import com.example.HotelManager.Service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/hotel")
public class UserController {

    private CustomerService customerService;
    private PaymentService paymentService;

    public UserController(CustomerService customerService, PaymentService paymentService){
        this.customerService=customerService;
        this.paymentService=paymentService;
    }


    @PostMapping("/api/hotel/create")
    public void createCustomer(@RequestParam Customer customer) {
        customerService.service(customer);
    }

    //If pay button is clicked
    @RequestMapping("/api/hotel/pay")
    public ResponseEntity<String> paymentStatus(@RequestParam Customer customer){
        return ResponseEntity.ok(paymentService.pay(customer));
    }

    @GetMapping("/get")
    public ResponseEntity<Customer> getCustomer(@RequestParam int Room_No){
        Customer c=customerService.getCustomer(Room_No);
        return ResponseEntity.ok(c);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteCustomer(@RequestParam int Room_No, Customer customer){
        customerService.deleteCustomer(Room_No, customer);
        return ResponseEntity.ok("Customer left the room");
    }
}
