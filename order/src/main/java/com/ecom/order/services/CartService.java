package com.ecom.order.services;

import com.ecom.order.clients.ProductServiceClient;
import com.ecom.order.clients.UserServiceClient;
import com.ecom.order.dto.CartItemRequest;
import com.ecom.order.dto.ProductResponse;
import com.ecom.order.dto.UserResponse;
import com.ecom.order.models.CartItem;

import com.ecom.order.repository.CartItemRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class CartService {


    private final CartItemRepository cartItemRepository;
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;

    public boolean addToCart(String userId, CartItemRequest request) {

        //look for product
        ProductResponse productResponse=productServiceClient.getProductDetails(request.getProductId());
        if(productResponse==null){
            return false;
        }
//        Product product = productOpt.get();
        if (productResponse.getStockQuantity() < request.getQuantity()) {
            return false;
        }


      UserResponse userResponse= userServiceClient.getUserDetails(userId);
        if(userResponse==null){
            return false;
        }
//        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
//        if (userOpt.isEmpty()) {
//            return false;
//        }
//
//        User user = userOpt.get();

        CartItem exisitingCartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());

        if (exisitingCartItem != null) {
            //update the qty
            exisitingCartItem.setQuantity(exisitingCartItem.getQuantity() + request.getQuantity());
            exisitingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(exisitingCartItem);
        } else {
            //create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, String productId) {


       CartItem cartItem= cartItemRepository.findByUserIdAndProductId(userId, productId);

        if(cartItem!=null){
            cartItemRepository.delete(cartItem);
            return true;
        }
        return false;
    }

    public List<CartItem> getCart(String userId) {
        return  cartItemRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
cartItemRepository.deleteByUserId(userId);
    }
}
