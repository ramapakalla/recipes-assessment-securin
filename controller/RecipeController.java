package com.securin.recipes.controller;

import com.securin.recipes.entity.Recipe;
import com.securin.recipes.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    // 0. Test endpoint
    @GetMapping("/hello")
    public String hello() {
        return "Recipes API is working!";
    }

    // 1. Get all recipes (paginated + sorted by rating)
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRecipes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Recipe> recipesPage = recipeService.getAllRecipes(page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("page", page);
        response.put("size", size);
        response.put("total", recipesPage.getTotalElements());
        response.put("data", recipesPage.getContent());

        return ResponseEntity.ok(response);
    }

    // 2. Search recipes by multiple filters
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchRecipes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String calories,
            @RequestParam(required = false) String total_time,
            @RequestParam(required = false) String rating) {

        List<Recipe> recipes = recipeService.searchRecipes(title, cuisine, calories, total_time, rating);
        return ResponseEntity.ok(Map.of("data", recipes));
    }
}
