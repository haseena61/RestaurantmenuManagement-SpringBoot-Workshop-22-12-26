package com.vcube.restaurantmenumanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantmenumanagement.model.RestaurantmenuManagement;
import com.vcube.restaurantmenumanagement.service.RestaurantmenumanagementServiceImpl;

//create Mapping
//http://localhost:8080/Restaurantmenu/getRestaurantmenu/
@RestController
@RequestMapping("/Restaurantmenu")
public class RestaurantmenuController {

	@Autowired
	RestaurantmenumanagementServiceImpl restaurantmenumanagementServiceImpl;
	
	@PutMapping("/update/{menuid}")
	RestaurantmenuManagement updateRestaurantmenu(@PathVariable long menuid,@RequestBody RestaurantmenuManagement restaurantmenumanagement) {
		return  restaurantmenumanagementServiceImpl. updateRestaurantmenu(restaurantmenumanagement,menuid);
		
		
	}

	@DeleteMapping("/delete/{menuid}")
	String deleteRestaurantmenu(@PathVariable long menuid) {
		restaurantmenumanagementServiceImpl.deleteRestaurantmenu(menuid);
		return "Restaurantmenu with Id" + menuid + "Delete sucessfully";
	}

	@GetMapping("getRestaurantmenu/cat/{category}")
	List<RestaurantmenuManagement> getRestaurantmenu(@PathVariable String category) {
		return restaurantmenumanagementServiceImpl.getRestaurantmenu(category);

	}

	@GetMapping("getRestaurantmenu/{menuid}")
	RestaurantmenuManagement getRestaurantmenu(@PathVariable long menuid) {
		return restaurantmenumanagementServiceImpl.getRestaurantmenu(menuid);

	}

	@GetMapping("/getAllrestaurantmenu")
	List<RestaurantmenuManagement> getAllRestaurantmenus() {
		return restaurantmenumanagementServiceImpl.getAllRestaurantmenus();
	}

	@GetMapping("/hello")

	String hello() {
		return "WELCOME TO SPRINGBOOT WORKSHOP";

	}

	@PostMapping("/create ")
	public RestaurantmenuManagement createRestaurantmenu(
			@RequestBody RestaurantmenuManagement restaurantmenumanagement) {
		return restaurantmenumanagementServiceImpl.createRestaurantmenu(restaurantmenumanagement);

	}

}
