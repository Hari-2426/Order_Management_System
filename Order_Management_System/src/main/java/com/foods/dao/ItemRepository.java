package com.foods.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foods.model.Item;


@Repository
public interface ItemRepository extends JpaRepository<Item, Integer> {

}
