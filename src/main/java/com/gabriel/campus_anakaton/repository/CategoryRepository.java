package com.gabriel.campus_anakaton.repository;

import com.gabriel.campus_anakaton.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query(
            value = "SELECT category.* FROM category AS category" +
                    "WHERE category.name = :name",
            nativeQuery = true
    )
    Optional<Category> findByCategory(@Param("category_name") String categoryName);
}
