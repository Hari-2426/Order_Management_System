package com.foods.dto;

public class ItemResponseDTO {

    private int itemId;
    private String itemName;
    private double itemPrice;
    private int quantity;
    private int rating;
    private double discount;

    public ItemResponseDTO() {
        super();
    }

    public ItemResponseDTO(int itemId, String itemName, double itemPrice,
                           int quantity, int rating, double discount) {
        super();
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.rating = rating;
        this.discount = discount;
    }

    public ItemResponseDTO(String itemName, double itemPrice,
                           int quantity, int rating, double discount) {
        super();
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.rating = rating;
        this.discount = discount;
    }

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

    @Override
    public String toString() {
        return "ItemResponseDTO [itemId=" + itemId +
                ", itemName=" + itemName +
                ", itemPrice=" + itemPrice +
                ", quantity=" + quantity +
                ", rating=" + rating +
                ", discount=" + discount + "]";
    }
}