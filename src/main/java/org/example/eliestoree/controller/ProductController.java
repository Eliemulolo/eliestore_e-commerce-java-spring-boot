package org.example.eliestoree.controller;

import org.example.eliestoree.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "products/list"; // src/main/resources/templates/products/list.html
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        var p = productService.findById(id).orElseThrow();
        model.addAttribute("product", p);
        return "products/details";
    }
}
