package com.shkvlnc.dream_shops.service.cart;

import com.shkvlnc.dream_shops.model.Cart;
import com.shkvlnc.dream_shops.model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);

    Cart initializeNewCart(User user);
    
    Cart getCartByUserId(Long userId);


    //    @Override
    //    public Cart initializeNewCart(User user) {
    //        return Optional.ofNullable(getCartByUserId(user.getId()))
    //                .orElseGet(() -> {
    //                    Cart cart = new Cart();
    //                    cart.setUser(user);
    //                    return cartRepository.save(cart);
    //                });
    //    }

}
