package com.klu.service;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;
import com.klu.model.Restaurent;
import com.klu.repo.RestaurentRepo;



@Service
public class RestaurentService {

    @Autowired
    private RestaurentRepo repo;

    public Restaurent addRestaurant(Restaurent r) {
        return repo.save(r);
    }

    public List<Restaurent> getAllRestaurants() {
        return repo.findAll();
    }
}
