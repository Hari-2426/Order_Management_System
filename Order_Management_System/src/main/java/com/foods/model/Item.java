package com.foods.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="items")
public class Item {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int itemId;
	private String itemName;
	private double price;
	private int rating;
	private double discount;
	private int quantity;
	
	public int getItemId() {
		return itemId;
	}
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public double getItemPrice() {
		return price;
	}
	public void setItemPrice(double d) {
		this.price = d;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
	public Item() {
		super();
	}
	public Item(int itemId, String itemName, int itemPrice, int rating, double discount,int quantity) {
		super();
		this.itemId = itemId;
		this.itemName = itemName;
		this.price = itemPrice;
		this.rating = rating;
		this.discount = discount;
		this.quantity=quantity;
	}
	public Item(String itemName, int itemPrice, int rating, double discount,int quantity) {
		super();
		this.itemName = itemName;
		this.price = itemPrice;
		this.rating = rating;
		this.discount = discount;
		this.quantity=quantity;
	}
	
	
	@Override
	public String toString() {
		return "Item [itemId=" + itemId + ", itemName=" + itemName + ", price=" + price + ", rating=" + rating
				+ ", discount=" + discount + ", quantity=" + quantity + "]";
	}
	
	
	
	
	

}
