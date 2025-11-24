package com.shkvlnc.dream_shops.service.order;


import com.shkvlnc.dream_shops.dto.OrderDto;
import com.shkvlnc.dream_shops.model.Order;


import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);

    //    public List<OrderDto> getUserOrders(Long userId) {

//    List<OrderDto> getUserOrders(Long userId);
//
//    OrderDto convertToDto(Order order);
}
