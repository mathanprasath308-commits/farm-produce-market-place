package com.farmmarketplace.farm_produce_marketplace.controller;

import com.farmmarketplace.farm_produce_marketplace.model.Order;
import com.farmmarketplace.farm_produce_marketplace.model.OrderItem;
import com.farmmarketplace.farm_produce_marketplace.model.Product;
import com.farmmarketplace.farm_produce_marketplace.repository.OrderRepository;
import com.farmmarketplace.farm_produce_marketplace.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.Map;

@Controller
@SessionAttributes("cart")
@RequestMapping("/checkout")
public class CheckoutController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CheckoutController(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String checkoutForm(Model model) {
        model.addAttribute("order", new Order());
        return "checkout";
    }

    @PostMapping
    public String placeOrder(@Valid @ModelAttribute("order") Order order,
                             BindingResult result,
                             @ModelAttribute("cart") Map<Long, Integer> cart,
                             SessionStatus sessionStatus,
                             Model model) {
        if (cart.isEmpty()) {
            result.reject("cart.empty", "Your cart is empty");
        }
        if (result.hasErrors()) {
            return "checkout";
        }

        // Convert cart to order items and decrement stock
        for (Map.Entry<Long, Integer> e : cart.entrySet()) {
            Product product = productRepository.findById(e.getKey()).orElse(null);
            if (product == null) continue;
            int qty = Math.max(1, e.getValue());
            // clamp quantity to available stock
            qty = Math.min(qty, product.getStock());
            if (qty <= 0) continue;

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(qty);
            order.getItems().add(item);

            product.setStock(product.getStock() - qty);
            productRepository.save(product);
        }

        Order saved = orderRepository.save(order);
        sessionStatus.setComplete();
        return "redirect:/checkout/success/" + saved.getId();
    }

    @GetMapping("/success/{id}")
    public String success(@PathVariable Long id, Model model) {
        Order order = orderRepository.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "success";
    }
}


