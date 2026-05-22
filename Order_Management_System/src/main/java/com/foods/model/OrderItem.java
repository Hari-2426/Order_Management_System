package com.foods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity

public class OrderItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderItemId;
	private double price;
	private int quantity;
	
	@ManyToOne
	@JoinColumn(name="item_id")
	private Item item;
	
	@ManyToOne
	@JoinColumn(name="order_id")
	private Order order;


	public Order getOrder() {
		return order;
	}


	public void setOrder(Order order) {
		this.order = order;
	}


	public int getOrderItemId() {
		return orderItemId;
	}


	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}


	public Item getItem() {
		return item;
	}


	public void setItem(Item item) {
		this.item = item;
	}




	public OrderItem(int orderItemId, double price, int quantity, Item item, Order order) {
		super();
		this.orderItemId = orderItemId;
		this.price = price;
		this.quantity = quantity;
		this.item = item;
		this.order = order;
	}


	public OrderItem() {
		super();
	}





	public OrderItem(double price, int quantity, Item item, Order order) {
		super();
		this.price = price;
		this.quantity = quantity;
		this.item = item;
		this.order = order;
	}


	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", price=" + price + ", quantity=" + quantity + ", item="
				+ item + ", order=" + order + "]";
	}


 

}
