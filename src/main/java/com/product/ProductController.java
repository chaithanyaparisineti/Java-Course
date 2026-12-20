package com.product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {
    @GetMapping({"/", "/product"})
    public String showProductForm(Model model) {
        if (!model.containsAttribute("product")) {
            model.addAttribute("product", new Product());
        }
        return "product";
    }
    @PostMapping("/submit")
    public String submitProduct(@ModelAttribute("product") Product product, Model model) {
        model.addAttribute("product", product);
        return "result";
    }
}
