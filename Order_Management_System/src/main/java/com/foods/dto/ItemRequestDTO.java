package com.foods.dto;

public class ItemRequestDTO {

    private String itemName;
    private double itemPrice;
    private int quantity;
    private double discount;

    public ItemRequestDTO() {
        super();
    }

    public ItemRequestDTO(String itemName, double itemPrice, int quantity, double discount) {
        super();
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.discount = discount;
    }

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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public String toString() {
        return "ItemRequestDTO [itemName=" + itemName +
                ", itemPrice=" + itemPrice +
                ", quantity=" + quantity +
                ", discount=" + discount + "]";
    }
}