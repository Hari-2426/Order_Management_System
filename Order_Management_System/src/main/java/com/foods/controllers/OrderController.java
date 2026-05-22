package com.foods.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;
import com.foods.servicesimp.OrderServiceImpl;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	
	@Autowired
	OrderServiceImpl orderService;
	@PostMapping("/orderItem")
	public OrderResponseDTO placeOrder(@RequestBody PlaceOrderRequestDTO orderRequest)
	{
		return orderService.placeOrders(orderRequest);
	}

}
