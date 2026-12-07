package com.example.HotelManager.Service;

import com.example.HotelManager.Entity.Customer;
import com.example.HotelManager.Notification.PopNotification;
import com.example.HotelManager.Repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;
    private AmountCalculation amountCalculation;
    private PopNotification popNotification;

    public CustomerService(CustomerRepository customerRepository,
                           AmountCalculation amountCalculation,
                           PopNotification popNotification){
        this.customerRepository=customerRepository;
        this.amountCalculation=amountCalculation;
        this.popNotification=popNotification;
    }



    public void service(Customer customer){
        boolean isAvailable =customerRepository.findByRoom_No(customer.getRoom_No());

        if(isAvailable)
            popNotification.notAvailablePop();
        else
            amountCalculation.payment(customer);
    }

    public Customer getCustomer(int id){
        return customerRepository.get(id);
    }

    public void deleteCustomer(int Room_No, Customer customer){
        customerRepository.delete(Room_No, customer);
    }
}