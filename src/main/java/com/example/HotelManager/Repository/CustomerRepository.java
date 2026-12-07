package com.example.HotelManager.Repository;

import com.example.HotelManager.Entity.Customer;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {

        ArrayList<Integer> rooms = new ArrayList<>();

        public void save(Customer customer) {
        //Entity.persist(customer)
        rooms.add(customer.getRoom_No());
    }

    public boolean findByRoom_No(int Room_No) {
        if(rooms.contains(Room_No))
            return true;
        return false;
    }

    public Customer get(int id) {
        return null;
    }

    public void delete(int Room_No, Customer customer){
            customer.setRoom_No(0);
            rooms.remove(Room_No);
    }
}
