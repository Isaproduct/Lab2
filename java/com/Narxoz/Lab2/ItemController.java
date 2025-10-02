package com.Narxoz.Lab2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", service.findAll());
        return "index";
    }

    @GetMapping("/items/{id}")
    public String details(@PathVariable Long id, Model model) {
        var item = service.findById(id).orElse(null);
        model.addAttribute("item", item);
        return "details";
    }
}
