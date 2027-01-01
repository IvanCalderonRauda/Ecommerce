package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.CartService;
import com.icodeap.ecommerce.domain.ItemCart;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping
    public String showCart(Model model, HttpSession httpSession) {
        System.out.println(cartService.getItemCarts());
        model.addAttribute("iduser", httpSession.getAttribute("iduser"));
        model.addAttribute("items", cartService.getItemCarts());
        model.addAttribute("total", cartService.getTotalCart());
        return "user/cart/cart";
    }

    @GetMapping("/delete/{id}")
    public String deleteProductCart(@PathVariable Integer id) {
        cartService.removeItemCart(id);
        return "redirect:/cart";
    }
}
