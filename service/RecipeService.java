package com.securin.recipes.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.securin.recipes.entity.Recipe;
import com.securin.recipes.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    private final ObjectMapper mapper = new ObjectMapper();

    public Page<Recipe> getAllRecipes(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        return recipeRepository.findAll(pageable);
    }

    public List<Recipe> searchRecipes(String title, String cuisine,
                                      String caloriesFilter, String totalTimeFilter,
                                      String ratingFilter) {
        return recipeRepository.findAll().stream()
                .filter(r -> (title == null || r.getTitle().toLowerCase().contains(title.toLowerCase())))
                .filter(r -> (cuisine == null || r.getCuisine().equalsIgnoreCase(cuisine)))
                .filter(r -> applyNumericFilter(r.getTotal_time(), totalTimeFilter))
                .filter(r -> applyNumericFilter(r.getRating(), ratingFilter))
                .filter(r -> applyCaloriesFilter(r.getNutrients(), caloriesFilter))
                .toList();
    }

    private boolean applyNumericFilter(Number value, String filter) {
        if (filter == null || value == null) return true;
        try {
            if (filter.startsWith(">=")) return value.doubleValue() >= Double.parseDouble(filter.substring(2));
            if (filter.startsWith("<=")) return value.doubleValue() <= Double.parseDouble(filter.substring(2));
            if (filter.startsWith(">")) return value.doubleValue() > Double.parseDouble(filter.substring(1));
            if (filter.startsWith("<")) return value.doubleValue() < Double.parseDouble(filter.substring(1));
            if (filter.startsWith("=")) return value.doubleValue() == Double.parseDouble(filter.substring(1));
        } catch (NumberFormatException e) {
            return true;
        }
        return true;
    }

    private boolean applyCaloriesFilter(String nutrientsJson, String filter) {
        if (filter == null || nutrientsJson == null) return true;
        try {
            JsonNode nutrients = mapper.readTree(nutrientsJson);
            if (!nutrients.has("calories")) return true;

            String calStr = nutrients.get("calories").asText().replaceAll("[^0-9]", ""); // strip "389 kcal"
            Double calories = calStr.isEmpty() ? null : Double.parseDouble(calStr);

            return applyNumericFilter(calories, filter);
        } catch (Exception e) {
            return true;
        }
    }

    public Recipe saveRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }
}
