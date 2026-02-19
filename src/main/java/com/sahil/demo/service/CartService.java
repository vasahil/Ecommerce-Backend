package com.sahil.demo.service;

import com.sahil.demo.Exception.ProductException;
import com.sahil.demo.model.Cart;
import com.sahil.demo.model.User;
import com.sahil.demo.request.AddItemRequest;

public interface CartItemService {

    public Cart createCart(User user);

    public String addCartItem(Long userId, AddItemRequest req) throws ProductException;

    public Cart findUserCart(Long userId);
}
