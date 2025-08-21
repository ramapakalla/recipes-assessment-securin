package com.securin.recipes;

import java.io.File;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.securin.recipes.entity.Recipe;
import com.securin.recipes.repository.RecipeRepository;

@SpringBootApplication
public class RecipesAssessmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecipesAssessmentApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(RecipeRepository recipeRepository) {
        return args -> {
            ObjectMapper mapper = new ObjectMapper();

            try {
                // Load JSON from resources
                File file = new ClassPathResource("US_recipes.json").getFile();

                if (!file.exists()) {
                    System.out.println("❌ File not found: " + file.getAbsolutePath());
                    return;
                }

                JsonNode root = mapper.readTree(file);
                int count = 0;

                for (JsonNode node : root) {
                    Recipe recipe = new Recipe();

                    recipe.setCuisine(node.hasNonNull("cuisine") ? node.get("cuisine").asText() : null);
                    recipe.setTitle(node.hasNonNull("title") ? node.get("title").asText() : null);

                    // Handle NaN safely
                    recipe.setRating(
                            node.hasNonNull("rating") && node.get("rating").isNumber()
                                    ? node.get("rating").asDouble()
                                    : null);

                    recipe.setPrep_time(
                            node.hasNonNull("prep_time") && node.get("prep_time").isInt()
                                    ? node.get("prep_time").asInt()
                                    : null);

                    recipe.setCook_time(
                            node.hasNonNull("cook_time") && node.get("cook_time").isInt()
                                    ? node.get("cook_time").asInt()
                                    : null);

                    recipe.setTotal_time(
                            node.hasNonNull("total_time") && node.get("total_time").isInt()
                                    ? node.get("total_time").asInt()
                                    : null);

                    recipe.setDescription(node.hasNonNull("description") ? node.get("description").asText() : null);

                    recipe.setNutrients(node.has("nutrients") ? node.get("nutrients").toString() : null);

                    recipe.setServes(node.hasNonNull("serves") ? node.get("serves").asText() : null);

                    recipeRepository.save(recipe);
                    count++;
                }

                System.out.println("✅ Loaded " + count + " recipes into database.");
            } catch (Exception e) {
                System.out.println("❌ Error loading recipes: " + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}
