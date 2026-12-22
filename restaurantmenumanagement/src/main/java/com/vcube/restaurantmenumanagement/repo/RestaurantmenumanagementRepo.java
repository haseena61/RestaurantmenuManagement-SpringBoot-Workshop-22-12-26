package com.vcube.restaurantmenumanagement.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.restaurantmenumanagement.model.RestaurantmenuManagement;

@Repository

public interface RestaurantmenumanagementRepo extends JpaRepository<RestaurantmenuManagement,Long>{



List<RestaurantmenuManagement> findByCategory(String category);
}
