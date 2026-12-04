package com.example.HotelManager.Repository;

import com.example.HotelManager.Entity.Customer;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepository {

    public void save(Customer customer) {
        //Entity.persist(customer);
    }


    public boolean findByRoom_No(int Room_No) {
    }

}
