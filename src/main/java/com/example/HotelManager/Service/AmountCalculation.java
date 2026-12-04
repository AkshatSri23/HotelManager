package com.example.HotelManager.Service;

import com.example.HotelManager.Entity.Customer;

public class AmountCalculation {

    public int AmountCalculation(Customer customer){

        int floor= customer.getRoom_No()/100;

        int amount=0;
        if(floor>=1 && floor<=5)
            amount=amount +2000;

        else if(floor>=6 && floor<=8)
            amount=amount+3000;

        else if(floor==9 && floor==10)
            amount=amount+4000;

        if(customer.isBar())
            amount=amount+2000;

        if(customer.isSea_facing())
            amount=amount+1000;

        Customer.setAmount(amount);
        return amount;
    }

}
