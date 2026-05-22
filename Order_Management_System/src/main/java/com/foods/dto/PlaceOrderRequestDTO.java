package com.foods.dto;

import java.util.List;


//ADD TO CART (MULTIPLE ITEMS)
public class PlaceOrderRequestDTO {
	
	
	private List<OrderItemRequestDTO> list;

	public List<OrderItemRequestDTO> getList() {
		return list;
	}

	public void setList(List<OrderItemRequestDTO> list) {
		this.list = list;
	}
	public PlaceOrderRequestDTO()
	{
		
	}
	public PlaceOrderRequestDTO(List<OrderItemRequestDTO> li)
	{
		this.list=li;
	}

	@Override
	public String toString() {
		return "PlaceOrderRequestDTO [list=" + list + "]";
	}
	

}
