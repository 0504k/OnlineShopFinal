package com.onlineshop.controller;

import com.onlineshop.service.CustomerService;
import com.onlineshop.service.OrderService;
import com.onlineshop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final ProductService productService;
    private final CustomerService customerService;
    private final OrderService orderService;

    public AdminController(
            ProductService productService,
            CustomerService customerService,
            OrderService orderService) {
        this.productService = productService;
        this.customerService = customerService;
        this.orderService = orderService;
    }

    @GetMapping("/admin")
    public String adminPanel(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("orders", orderService.getAllOrders());

        return "admin";
    }
}