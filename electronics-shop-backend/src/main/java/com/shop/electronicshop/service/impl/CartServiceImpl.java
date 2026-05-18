package com.shop.electronicshop.service.impl;

import com.shop.electronicshop.entity.Cart;
import com.shop.electronicshop.entity.CartItem;
import com.shop.electronicshop.entity.Product;
import com.shop.electronicshop.entity.User;
import com.shop.electronicshop.repository.ICartItemRepository;
import com.shop.electronicshop.repository.ICartRepository;
import com.shop.electronicshop.repository.IProductRepository;
import com.shop.electronicshop.repository.IUserRepository;
import com.shop.electronicshop.dto.request.CartRequest;
import com.shop.electronicshop.dto.response.CartResponse;
import com.shop.electronicshop.security.CustomUserDetail;
import com.shop.electronicshop.service.ICartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Transactional
public class CartServiceImpl implements ICartService {

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private ICartRepository cartRepository;

    @Autowired
    private ICartItemRepository cartItemRepository;

    @Override
    public CartResponse getCart() {
        Integer userId = ((CustomUserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        Cart cart = cartRepository.findByUserId(userId).orElse(new Cart(userRepository.findById(userId).get()));
        if (Objects.isNull(cart.getId())) {
            cartRepository.save(cart);
        }
        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());
        return new CartResponse(cart.getId(), cartItems, userRepository.findById(userId).get());
    }

    @Override
    public void updateCartItem(CartRequest request) {
        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new UsernameNotFoundException("Product not found."));
        Cart cart = new Cart();
        Integer userId = ((CustomUserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        Optional<Cart> oCart = cartRepository.findByUserId(userId);
        User user = userRepository.findById(userId).get();
        if (oCart.isEmpty()) {
            cart.setUser(user);
            cartRepository.save(cart);
        } else {
            cart = oCart.get();
        }
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), request.getProductId()).orElse(new CartItem(cart, product, 0));
        int newQuantity = cartItem.getQuantity() + request.getQuantity();
        if (newQuantity > 0) {
            cartItem.setQuantity(newQuantity);
            cartItemRepository.save(cartItem);
        } else if (newQuantity == 0) {
            cartItemRepository.delete(cartItem);
        }
    }
}
