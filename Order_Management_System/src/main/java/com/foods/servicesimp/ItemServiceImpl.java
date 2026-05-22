package com.foods.servicesimp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foods.dao.ItemRepository;
import com.foods.dto.ItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.ItemUpdateDTO;
import com.foods.model.Item;
import com.foods.servicesinterface.ItemServiceInterface;

@Service
public class ItemServiceImpl implements ItemServiceInterface{
	@Autowired
	ItemRepository itemRepo;

	@Override
	public ItemResponseDTO addItems(ItemRequestDTO add) {
		
		Item item=new Item();
		item.setItemName(add.getItemName());
		item.setItemPrice(add.getItemPrice());
		item.setQuantity(add.getQuantity());
		item.setDiscount(add.getDiscount());
		
		Item save = itemRepo.save(item);
		ItemResponseDTO response = new ItemResponseDTO();
		BeanUtils.copyProperties(save, response);
		
		return response;
	}

	@Override
	public ItemResponseDTO updateItem(int id,ItemUpdateDTO updateItem) {
		 Item item = itemRepo.findById(id).get();
		 item.setItemPrice(updateItem.getItemPrice());
		 item.setRating(updateItem.getItemRating());
		 item.setDiscount(updateItem.getItemRating());
		 Item save = itemRepo.save(item);
		 ItemResponseDTO response=new ItemResponseDTO();
		 BeanUtils.copyProperties(save, response);
		 return response;
	}

	@Override
	public List<ItemResponseDTO> getAllItems() {
		
		List<Item> all = itemRepo.findAll();
		
		List<ItemResponseDTO> list = all.stream()
		.map(item->
		{
			ItemResponseDTO it=new ItemResponseDTO();
			BeanUtils.copyProperties(item, it);
			return it;
		})
		.toList();
		return list ;
	}

	@Override
	public ItemResponseDTO getItemById(int itemId) {
		Item item = itemRepo.findById(itemId).get();
		ItemResponseDTO response=new ItemResponseDTO();
		BeanUtils.copyProperties(item, response);
		
		return response;
	}

	@Override
	public List<ItemResponseDTO> getAllItemsByDiscount(Double discount) {
		List<Item> all = itemRepo.findAll();
		if(discount==null)
			{
			List<ItemResponseDTO> list = all.stream()
			.map(item->
			{
				ItemResponseDTO it=new ItemResponseDTO();
				BeanUtils.copyProperties(item, it);
				return it;
			})
			.toList();
			return list ;
			}
		List<ItemResponseDTO> list=
		all.stream().filter(item->item.getDiscount()>discount).map(item->
		{
			ItemResponseDTO it=new ItemResponseDTO();
			BeanUtils.copyProperties(item, it);
			return it;
		})
		.toList();
		
		
		return list;
	}
	
	public String deleteItem(int id)
	{
		Item item = itemRepo.findById(id).get();
		return "Item Deleted " +item;
		
	}

}
