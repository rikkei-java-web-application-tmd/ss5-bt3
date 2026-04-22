package com.restaurant.bt3.controller;

import com.restaurant.bt3.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DishController {

    private final DishService service;

    public DishController(DishService service) {
        this.service = service;
    }

    @GetMapping("/dishes")
    public String showList(Model model) {
        model.addAttribute("dishes", service.getAllDishes());
        return "dish-list";
    }
}