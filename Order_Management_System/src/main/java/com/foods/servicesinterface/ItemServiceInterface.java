package com.foods.servicesinterface;

import java.util.List;

import com.foods.dto.ItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.ItemUpdateDTO;

public interface ItemServiceInterface {
	
	
	public ItemResponseDTO addItems(ItemRequestDTO add);
	
	public ItemResponseDTO updateItem(int id,ItemUpdateDTO updateItem);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO getItemById(int itemId);
	
	
	public List<ItemResponseDTO> getAllItemsByDiscount(Double discount);
	
	public String deleteItem(int id);

}
