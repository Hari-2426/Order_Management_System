package com.foods.dto;

public class OrderItemRequestDTO {
	
	private int itemId;
	private int quantity;
	public int getItemId() {
		return itemId;
	}
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public OrderItemRequestDTO(int itemId, int quantity) {
		super();
		this.itemId = itemId;
		this.quantity = quantity;
	}
	
	public OrderItemRequestDTO()
	{
		
	}
	@Override
	public String toString() {
		return "OrderItemRequestDTO [itemId=" + itemId + ", quantity=" + quantity + "]";
	}
	

}
