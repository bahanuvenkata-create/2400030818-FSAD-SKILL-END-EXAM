package com.klu.model;



import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Restaurent {

    @Id
    private int id;   // manually provided

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    // Getters & Setters
}
