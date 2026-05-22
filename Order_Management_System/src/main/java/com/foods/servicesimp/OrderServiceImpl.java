package com.foods.servicesimp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foods.dao.ItemRepository;
import com.foods.dao.OrderRepository;
import com.foods.dto.OrderItemRequestDTO;
import com.foods.dto.OrderItemResponseDTO;
import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;
import com.foods.model.Item;
import com.foods.model.Order;
import com.foods.model.OrderItem;
import com.foods.servicesinterface.OrderServiceInterface;

@Service
public class OrderServiceImpl implements OrderServiceInterface {

    @Autowired
    ItemRepository ir;

    @Autowired
    OrderRepository or;

    @Override
    public OrderResponseDTO placeOrders(PlaceOrderRequestDTO orders) {

        List<OrderItemRequestDTO> orderItemsList = orders.getList();

        List<OrderItem> orderItems = new ArrayList<OrderItem>();

        Order finalOrder = new Order();

        double finalOrderPrice = 0;

        for (OrderItemRequestDTO order : orderItemsList) {

            // Fetch item from database
            Item item = ir.findById(order.getItemId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));

            // Check stock availability
            if (order.getQuantity() > item.getQuantity()) {

                throw new RuntimeException(
                        "Only " + item.getQuantity()
                                + " quantity available for item : "
                                + item.getItemName());
            }

            // Reduce available stock
            item.setQuantity(item.getQuantity() - order.getQuantity());

            // Save updated item quantity
            ir.save(item);

            // Create OrderItem
            OrderItem orderItem = new OrderItem();

            orderItem.setItem(item);

            orderItem.setQuantity(order.getQuantity());

            double price = order.getQuantity() * item.getItemPrice();

            finalOrderPrice += price;

            orderItem.setPrice(price);

            orderItems.add(orderItem);
        }

        // Set order details
        finalOrder.setList(orderItems);

        finalOrder.setPrice(finalOrderPrice);

        // Save order
        Order save = or.save(finalOrder);

        // Prepare response
        OrderResponseDTO response = new OrderResponseDTO();

        List<OrderItemResponseDTO> responseList = new ArrayList<OrderItemResponseDTO>();

        List<OrderItem> list = save.getList();

        for (OrderItem oi : list) {

            OrderItemResponseDTO orderResponse = new OrderItemResponseDTO();

            orderResponse.setItemName(oi.getItem().getItemName());

            orderResponse.setQuantity(oi.getQuantity());

            orderResponse.setItemPrice(oi.getItem().getItemPrice());

            orderResponse.setSubTotal(oi.getPrice());

            responseList.add(orderResponse);
        }

        response.setOrderId(save.getOrderId());

        response.setList(responseList);

        response.setTotalAmount(finalOrderPrice);

        return response;
    }
}