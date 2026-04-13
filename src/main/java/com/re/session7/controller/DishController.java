package com.re.session7.controller;

import com.re.session7.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {

        List<String> categories = getCategories();
        model.addAttribute("categories", categories);

        model.addAttribute("dish", new Dish());
        return "dish-add";
    }


    @GetMapping("/edit")
    public String showEditForm(Model model) {
        List<String> categories = getCategories();
        model.addAttribute("categories", categories);

        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    @GetMapping("/search")
    public String showSearchPage(Model model) {
        List<String> categories = getCategories();
        model.addAttribute("categories", categories);

        return "dish-search";
    }
}