package com.securin.recipes.loader;

import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class RecipeLoader implements CommandLineRunner {

    // You can store recipes here or inject a repository
    private final List<JsonNode> recipes = new ArrayList<>();

    @Override
    public void run(String... args) throws Exception {
    	 // Load JSON from classpath
        InputStream is = new ClassPathResource("US_recipes.json").getInputStream();

        // Enable ALLOW_NON_NUMERIC_NUMBERS to handle NaN
        ObjectMapper mapper = new ObjectMapper()
                .enable(JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS.mappedFeature());

        // Parse JSON
        JsonNode recipes = mapper.readTree(is);

        System.out.println("Recipes loaded: " + recipes.size());
    }

    // Optional getter
    public List<JsonNode> getRecipes() {
        return recipes;
    }
}
