package com.foods.servicesinterface;

import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;

public interface OrderServiceInterface {
	
	public OrderResponseDTO placeOrders(PlaceOrderRequestDTO orders);

}
