package com.example.HotelManager.Service;

import com.example.HotelManager.Entity.Customer;
import com.example.HotelManager.Repository.CustomerRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class PaymentService {

    private CustomerRepository customerRepository;
    public PaymentService(CustomerRepository customerRepository) {
        this.customerRepository=customerRepository;
    }

    public String pay(Customer customer){
        System.out.println("Payment of "+ customer.getAmount()+" is completed");
        customerRepository.save(customer);
        return null;
    }
}
