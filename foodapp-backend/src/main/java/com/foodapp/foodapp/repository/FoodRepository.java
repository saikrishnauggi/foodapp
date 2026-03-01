package com.foodapp.foodapp.repository;

import com.foodapp.foodapp.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface FoodRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByActiveTrue();
}

