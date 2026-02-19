package com.sahil.demo.ServiceImpl;

import com.sahil.demo.Exception.CartItemException;
import com.sahil.demo.Exception.UserException;
import com.sahil.demo.model.Cart;
import com.sahil.demo.model.CartItem;
import com.sahil.demo.model.Product;
import com.sahil.demo.model.User;
import com.sahil.demo.repository.CartItemRepository;
import com.sahil.demo.repository.CartRepository;
import com.sahil.demo.service.CartItemService;
import com.sahil.demo.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartItemServiceImpl implements CartItemService {

    private CartItemRepository cartItemRepository;
    private UserService userService;
    private CartRepository cartRepository;

    public CartItemServiceImpl(CartItemRepository cartItemRepository, UserService userService, CartRepository cartRepository){
            this.cartItemRepository = cartItemRepository;
            this.cartRepository = cartRepository;
            this.userService = userService;
    }

    @Override
    public CartItem createCartItem(CartItem cartItem) {
        cartItem.setQuantity(1);
        cartItem.setPrice(cartItem.getProduct().getPrice()* cartItem.getQuantity());
        cartItem.setDiscountPrice(cartItem.getProduct().getDiscountedPrice()*cartItem.getQuantity());

        CartItem createdCartItem = cartItemRepository.save(cartItem);

        return createdCartItem;
    }

    @Override
    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws CartItemException, UserException {

        CartItem item = findCartItemById(id);
        User user = userService.findUserById(userId);

        if(user.getId().equals(userId)){
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(item.getQuantity()*item.getProduct().getPrice());
            item.setDiscountPrice(cartItem.getProduct().getDiscountedPrice()*cartItem.getQuantity());
        }
        return cartItemRepository.save(item);
    }

    @Override
    public CartItem isCartItemExit(Cart cart, Product product, String size, Long userId) {
        CartItem cartItem = cartItemRepository.isCartItemExist(cart, product, size, userId);
        return cartItem;
    }

    @Override
    public void removeCartItem(Long userId, Long CartItemId) throws CartItemException, UserException {

        CartItem cartItem = findCartItemById(CartItemId);
        User user = userService.findUserById(cartItem.getUserId());

        User reqUser = userService.findUserById(userId);

        if(user.getId().equals(reqUser.getId())){
            cartItemRepository.deleteById(CartItemId);
        }else{
            throw new UserException("you can't remove another user item");
        }

    }

    @Override
    public CartItem findCartItemById(Long cartItemId) throws CartItemException {
        Optional<CartItem> opt = cartItemRepository.findById(cartItemId);
        if(opt.isPresent()){
            return opt.get();
        }
         throw new CartItemException("cartItem not found with id"+cartItemId);
    }
}
