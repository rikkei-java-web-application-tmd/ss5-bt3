package com.restaurant.bt3.service;

import com.restaurant.bt3.model.Dish;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DishService {

    private List<Dish> list = new ArrayList<>();

    public DishService() {
        list.add(new Dish(1, "Cá hồi nướng", 250000, true));
        list.add(new Dish(2, "Bò bít tết", 300000, false));
        list.add(new Dish(3, "Mì Ý", 150000, true));
        list.add(new Dish(4, "Gà rán", 120000, true));
    }

    public List<Dish> getAllDishes() {
        return list;
    }

    public Dish findById(int id) {
        return list.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void update(Dish updated) {
        for (Dish d : list) {
            if (d.getId() == updated.getId()) {
                d.setName(updated.getName());
                d.setPrice(updated.getPrice());
                d.setAvailable(updated.isAvailable());
            }
        }
    }
}