package com.klu.repo;



import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.Restaurent;

public interface RestaurentRepo extends JpaRepository<Restaurent, Integer> {
}