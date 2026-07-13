package com.farmmarketplace.farm_produce_marketplace.controller;

import com.farmmarketplace.farm_produce_marketplace.model.Product;
import com.farmmarketplace.farm_produce_marketplace.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@SessionAttributes("cart")
@RequestMapping("/cart")
public class CartController {

    private final ProductRepository productRepository;

    public CartController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @ModelAttribute("cart")
    public Map<Long, Integer> cart() {
        return new HashMap<>();
    }

    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId, @RequestParam(defaultValue = "1") int quantity, @ModelAttribute("cart") Map<Long, Integer> cart) {
        productRepository.findById(productId).ifPresent(p -> {
            int newQty = cart.getOrDefault(productId, 0) + Math.max(1, quantity);
            cart.put(productId, newQty);
        });
        return "redirect:/cart";
    }

    @PostMapping("/remove/{productId}")
    public String remove(@PathVariable Long productId, @ModelAttribute("cart") Map<Long, Integer> cart) {
        cart.remove(productId);
        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(@ModelAttribute("cart") Map<Long, Integer> cart, Model model) {
        Map<Product, Integer> items = new HashMap<>();
        double total = 0.0;
        for (Map.Entry<Long, Integer> e : cart.entrySet()) {
            Product p = productRepository.findById(e.getKey()).orElse(null);
            if (p != null) {
                items.put(p, e.getValue());
                total += p.getPrice() * e.getValue();
            }
        }
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/clear")
    public String clear(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "redirect:/cart";
    }
}


