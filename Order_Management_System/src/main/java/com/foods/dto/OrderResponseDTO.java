package com.foods.dto;

import java.util.List;

public class OrderResponseDTO {
	
	private int orderId;
	private double totalAmount;
	
	private List<OrderItemResponseDTO> list;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public List<OrderItemResponseDTO> getList() {
		return list;
	}



	public void setList(List<OrderItemResponseDTO> list) {
		this.list = list;
	}
	
	public OrderResponseDTO(int orderId, double totalAmount, List<OrderItemResponseDTO> list) {
		super();
		this.orderId = orderId;
		this.totalAmount = totalAmount;
		this.list = list;
	}
	
	public OrderResponseDTO()
	{
		
	}

	@Override
	public String toString() {
		return "OrderResponseDTO [orderId=" + orderId + ", totalAmount=" + totalAmount + ", list=" + list + "]";
	}
	

}
