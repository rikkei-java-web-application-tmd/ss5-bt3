package com.restaurant.bt3.service;

import com.restaurant.bt3.model.Dish;
import java.util.*;

public class AdminDishService {

    private static final List<Dish> list = new ArrayList<>();

    static {
        list.add(new Dish(1, "Cá hồi", 200000, true));
        list.add(new Dish(2, "Bò bít tết", 300000, false));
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