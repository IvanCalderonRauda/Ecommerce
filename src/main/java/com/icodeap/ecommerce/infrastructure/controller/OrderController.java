package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.CartService;
import com.icodeap.ecommerce.application.service.OrderProductService;
import com.icodeap.ecommerce.application.service.OrderService;
import com.icodeap.ecommerce.application.service.ProductService;
import com.icodeap.ecommerce.application.service.StockService;
import com.icodeap.ecommerce.application.service.UserService;
import com.icodeap.ecommerce.application.service.ValidateStock;
import com.icodeap.ecommerce.domain.ItemCart;
import com.icodeap.ecommerce.domain.Order;
import com.icodeap.ecommerce.domain.OrderProduct;
import com.icodeap.ecommerce.domain.Product;
import com.icodeap.ecommerce.domain.Stock;
import com.icodeap.ecommerce.domain.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final CartService cartService;
    private final UserService userService;
    private final OrderService orderService;
    private final OrderProductService orderProductService;
    private final ProductService productService;
    private final StockService stockService;
    private final ValidateStock validateStock;

    public OrderController(CartService cartService, UserService userService, OrderService orderService,
                           OrderProductService orderProductService, ProductService productService,
                           StockService stockService, ValidateStock validateStock) {
        this.cartService = cartService;
        this.userService = userService;
        this.orderService = orderService;
        this.orderProductService = orderProductService;
        this.productService = productService;
        this.stockService = stockService;
        this.validateStock = validateStock;
    }

    @GetMapping("/summary")
    public String summaryOrder(Model model, HttpSession httpSession) {
        Integer iduser = (Integer) httpSession.getAttribute("iduser");
        User user = userService.getUserById(iduser);
        model.addAttribute("iduser", iduser);
        model.addAttribute("user", user);
        model.addAttribute("items", cartService.getItemCarts());
        model.addAttribute("total", cartService.getTotalCart());
        return "user/sumaryorder";
    }

    @GetMapping("/save")
    public String createOrder(HttpSession httpSession, RedirectAttributes redirectAttributes) {
        Integer iduser = (Integer) httpSession.getAttribute("iduser");
        User user = userService.getUserById(iduser);
        Order order = new Order();
        order.setUserId(user.getId());
        order.setStatus("PAGADO");
        order.setDateCreated(LocalDateTime.now());
        Order savedOrder = orderService.saveOrder(order);

        for (ItemCart itemCart : cartService.getItemCarts()) {
            Product product = productService.getProductById(itemCart.getIdProduct());

            OrderProduct orderProduct = new OrderProduct();
            orderProduct.setProduct(product);
            orderProduct.setOrder(savedOrder);
            orderProduct.setQuantity(itemCart.getQuantity());
            orderProduct.setPrice(itemCart.getPrice());
            orderProductService.saveOrderProduct(orderProduct);

            Stock stock = new Stock();
            stock.setProduct(product);
            stock.setUnitOut(itemCart.getQuantity());
            stock.setDescription("Venta de producto");
            stock.setDateCreated(LocalDateTime.now());
            Stock calculatedStock = validateStock.calculateBalance(stock);
            stockService.saveStock(calculatedStock);
        }

        cartService.removeAllItems();
        redirectAttributes.addFlashAttribute("iduser", iduser);
        return "redirect:/home";
    }
}
