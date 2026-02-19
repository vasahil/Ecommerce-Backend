package com.sahil.demo.service;

import com.sahil.demo.Exception.CartItemException;
import com.sahil.demo.Exception.UserException;
import com.sahil.demo.model.Cart;
import com.sahil.demo.model.CartItem;
import com.sahil.demo.model.Product;
import com.sahil.demo.model.User;

public interface CartItemService {

    public CartItem createCartItem(CartItem cartItem);

    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws CartItemException, UserException;

    public CartItem isCartItemExit(Cart cart, Product product, String size, Long userId);

    public void removeCartItem(Long userId, Long CartItemId) throws CartItemException, UserException;

    public CartItem findCartItemById(Long cartItemId) throws CartItemException;
}
