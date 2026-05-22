package com.foods.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foods.dto.ItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.ItemUpdateDTO;
import com.foods.servicesimp.ItemServiceImpl;

@RestController
public class ItemController {
	
	@Autowired
	ItemServiceImpl itemService;
	
	@PostMapping("/addItems")
	public ItemResponseDTO addItem(@RequestBody ItemRequestDTO add)
	{
		return itemService.addItems(add);
	}
	
	@PutMapping("/updateItem/{id}")
	public ItemResponseDTO updateItem(@PathVariable int id,@RequestBody ItemUpdateDTO updateItems)
	{
		return itemService.updateItem(id,updateItems);
	}
	
	@GetMapping("/get")
	public List<ItemResponseDTO> getAllItems()
	{
		return itemService.getAllItems();
	}
	
	@GetMapping("/getItemById/{id}")
	public ItemResponseDTO getItemById(@PathVariable int id)
	{
		return itemService.getItemById(id);
	}
	
	@GetMapping("/discount")
	public List<ItemResponseDTO> getItemsByDiscount(@RequestParam(name="discount",required = false) Double discount)
	{
		return itemService.getAllItemsByDiscount(discount);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteItem(@PathVariable int id)
	{
		return itemService.deleteItem(id);
	}
}
