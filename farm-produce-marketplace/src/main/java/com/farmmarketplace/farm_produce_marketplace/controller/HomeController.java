package com.farmmarketplace.farm_produce_marketplace.controller;

import com.farmmarketplace.farm_produce_marketplace.model.Product;
import com.farmmarketplace.farm_produce_marketplace.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "q", required = false) String query,
                       @RequestParam(value = "page", required = false, defaultValue = "0") int page,
                       @RequestParam(value = "size", required = false, defaultValue = "12") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(Math.max(page, 0), Math.max(size, 1));
        Page<Product> productsPage = (query == null || query.isBlank())
                ? productRepository.findAll(pageable)
                : productRepository.findByNameContainingIgnoreCase(query.trim(), pageable);

        model.addAttribute("productsPage", productsPage);
        model.addAttribute("q", query);
        model.addAttribute("page", productsPage.getNumber());
        model.addAttribute("size", productsPage.getSize());
        model.addAttribute("totalPages", productsPage.getTotalPages());
        return "index";
    }
}


