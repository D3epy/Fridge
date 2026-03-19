package dev.d3epy.fridge.controller;

import dev.d3epy.fridge.model.Food;
import dev.d3epy.fridge.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> getFoods() {return foodService.getAll();}

    @PostMapping
    public Food create(@RequestBody Food food ){return foodService.save(food);}


}
