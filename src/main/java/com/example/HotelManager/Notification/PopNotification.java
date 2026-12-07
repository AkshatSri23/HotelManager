package com.example.HotelManager.Notification;

import org.springframework.stereotype.Component;

@Component
public class PopNotification {

    public String notAvailablePop()
    {
        System.out.println("Selected Room is NOT AVAILABLE!!");
        System.out.println("Please select another room...");
        return null;
    }

    public String failedPop()
    {
        System.out.println("Payment Failed!!");
        return null;
    }
}
