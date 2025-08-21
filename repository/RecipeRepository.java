package com.securin.recipes.repository;

import com.securin.recipes.entity.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    @Query("SELECT r FROM Recipe r " +
           "WHERE (:title IS NULL OR LOWER(r.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
           "AND (:cuisine IS NULL OR LOWER(r.cuisine) LIKE LOWER(CONCAT('%', :cuisine, '%'))) " +
           "AND (:calories IS NULL OR r.nutrients LIKE CONCAT('%', :calories, '%')) " +
           "AND (:totalTime IS NULL OR CAST(r.totalTime AS string) LIKE CONCAT('%', :totalTime, '%')) " +
           "AND (:rating IS NULL OR CAST(r.rating AS string) LIKE CONCAT('%', :rating, '%'))")
    Page<Recipe> findByFilters(
            @Param("title") String title,
            @Param("cuisine") String cuisine,
            @Param("calories") String calories,
            @Param("totalTime") String totalTime,
            @Param("rating") String rating,
            Pageable pageable
    );
}
