package com.klu.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Restaurent;
import com.klu.service.RestaurentService;

@RestController
@RequestMapping("/restaurant")
public class RestaurentController {

    @Autowired
    private RestaurentService service;

    // POST - Add Restaurant
    @PostMapping("/add")
    public Restaurent addRestaurent(@RequestBody Restaurent r) {
        return service.addRestaurant(r);
    }

    // GET - Fetch All
    @GetMapping("/all")
    public List<Restaurent> getAllRestaurents() {
        return service.getAllRestaurants();
    }
}