package com.vcube.restaurantmenumanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.restaurantmenumanagement.model.RestaurantmenuManagement;
import com.vcube.restaurantmenumanagement.repo.RestaurantmenumanagementRepo;
@ Service
public class RestaurantmenumanagementServiceImpl implements RestaurantmenumanagementService {
	@ Autowired
	RestaurantmenumanagementRepo restaurantmenumanagementRepo;

	@Override
	public RestaurantmenuManagement createRestaurantmenu(RestaurantmenuManagement restaurantmenumanagement) {
	
		return restaurantmenumanagementRepo.save(restaurantmenumanagement);// insertion the data
	}

	@Override
	public List<RestaurantmenuManagement> getAllRestaurantmenus() {
	
		return restaurantmenumanagementRepo.findAll();//reading all the rows
	}

	@Override
	public RestaurantmenuManagement getRestaurantmenu(long menuid) {
	
		return restaurantmenumanagementRepo.findById(menuid).get();// read the restaurantmenu based on id
	}

	@Override
	public List<RestaurantmenuManagement> getRestaurantmenu(String category) {
	
		return restaurantmenumanagementRepo.findByCategory(category) ;
	}

	@Override
	public RestaurantmenuManagement updateRestaurantmenu(RestaurantmenuManagement restaurantmenumanagement,
			long menuid) {
		RestaurantmenuManagement dbRestaurantmenuManagement=getRestaurantmenu(menuid);
		dbRestaurantmenuManagement.setPrice(restaurantmenumanagement.getPrice());
		dbRestaurantmenuManagement.setPreparationTime(restaurantmenumanagement.getPreparationTime());
		return restaurantmenumanagementRepo.save(dbRestaurantmenuManagement) ;
	}

	@Override
	public void deleteRestaurantmenu(long menuid) {
	
		restaurantmenumanagementRepo.deleteById(menuid);
		
	}

}
