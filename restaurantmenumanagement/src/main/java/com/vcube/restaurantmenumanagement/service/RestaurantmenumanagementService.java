package com.vcube.restaurantmenumanagement.service;

import java.util.List;

import com.vcube.restaurantmenumanagement.model.RestaurantmenuManagement;

//interface tells what to do

public interface RestaurantmenumanagementService {

//create a Restaurantmenumanagement
	
 public abstract RestaurantmenuManagement createRestaurantmenu(RestaurantmenuManagement restaurantmenumanagement);
	
	// read all the Restaurantmenumanagement
public abstract	List<RestaurantmenuManagement>getAllRestaurantmenus();
	
	// read the Restaurantmenumanagement by id

public abstract RestaurantmenuManagement getRestaurantmenu(long menuid);
	
	//read the Restaurantmenumanagement by category 
public abstract List<RestaurantmenuManagement> getRestaurantmenu(String category);
	
	// update Restaurantmenumanagement
public abstract RestaurantmenuManagement updateRestaurantmenu(RestaurantmenuManagement restaurantmenumanagement,long menuid);
	// delete Restaurantmenumanagement
public abstract void deleteRestaurantmenu(long menuid);

	
}
