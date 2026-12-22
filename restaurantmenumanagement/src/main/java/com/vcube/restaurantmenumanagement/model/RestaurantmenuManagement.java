package com.vcube.restaurantmenumanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="RestaurantmenuManagement80")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantmenuManagement {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
   Long menuid;
   String itemname;
   String descripiction;
   String category;
   Double price;
   Integer quantity;
   Boolean isAvailable;
   String foodtype;
   Integer preparationTime;
  
}
