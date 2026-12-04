package com.example.HotelManager.Service;

import com.example.HotelManager.Entity.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public ResponseEntity<String> service(Customer customer){
        boolean isAvailable =customerRepository.findByRoom_No(customer.getRoom_No());

        if(isAvailable)
            return ResponseEntity.ok(pop_Up.notAvailablePop_Up);
        else
        {
            return ResponseEntity.ok(amountCalculation.payment(customer));
        }
    }




    }

}
