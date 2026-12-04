package com.example.HotelManager.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Customer {


    @Id
    @GeneratedValue
    private int id;

    private int Room_No;

    private String Name;

    private String Address;

    private LocalDateTime in_date;

    private LocalDateTime out_date;

    private int person;

    private boolean bar;

    private boolean sea_facing;

    private int amount;
}
