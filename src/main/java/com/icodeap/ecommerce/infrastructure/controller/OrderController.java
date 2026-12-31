package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.CartService;
import com.icodeap.ecommerce.application.service.UserService;
import com.icodeap.ecommerce.domain.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final CartService cartService;
    private final UserService userService;

    public OrderController(CartService cartService, UserService userService) {
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping("/summary")
    public String summaryOrder(Model model) {
        User user = userService.getUserById(1);
        model.addAttribute("user", user);
        model.addAttribute("items", cartService.getItemCarts());
        model.addAttribute("total", cartService.getTotalCart());
        return "user/sumaryorder";
    }
}
