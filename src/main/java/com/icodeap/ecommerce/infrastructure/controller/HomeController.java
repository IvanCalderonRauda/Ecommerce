package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.ProductService;
import com.icodeap.ecommerce.domain.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home")
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping()
    public String home(Model model){
        Iterable<Product> products = productService.getProducts();
        model.addAttribute("products", products);
        return "home";
    }

    @GetMapping("/productdetail/{id}")
    public String productDetail(@PathVariable Integer id, Model model){
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "user/productdetail";
    }
}
