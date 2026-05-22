package com.foods.dto;

public class OrderItemResponseDTO {
	
	
	private String itemName;
	private double itemPrice;
	private int quantity;
	private double subTotal;
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public double getItemPrice() {
		return itemPrice;
	}
	public void setItemPrice(double itemPrice) {
		this.itemPrice = itemPrice;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getSubTotal() {
		return subTotal;
	}
	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}
	public OrderItemResponseDTO(String itemName, double itemPrice, int quantity, double subTotal) {
		super();
		this.itemName = itemName;
		this.itemPrice = itemPrice;
		this.quantity = quantity;
		this.subTotal = subTotal;
	}
	public OrderItemResponseDTO()
	{
		
	}
	@Override
	public String toString() {
		return "OrderItemResponseDTO [itemName=" + itemName + ", itemPrice=" + itemPrice + ", quantity=" + quantity
				+ ", subTotal=" + subTotal + "]";
	}
	

}
