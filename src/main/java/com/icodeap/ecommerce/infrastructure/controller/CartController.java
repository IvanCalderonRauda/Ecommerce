package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.CartService;
import com.icodeap.ecommerce.domain.ItemCart;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public String addProductCart(ItemCart itemCart) {
        cartService.addItemCart(itemCart);
        System.out.println(cartService.getItemCarts());
        return "redirect:/home/productdetail/" + itemCart.getIdProduct();
    }
}
