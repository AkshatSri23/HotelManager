package com.example.HotelManager.Service;

import com.example.HotelManager.Entity.Customer;

public class PaymentService {

    public String pay(){
        String s="Payment of "+ Customer.getAmount()+" is completed";
    }


}
