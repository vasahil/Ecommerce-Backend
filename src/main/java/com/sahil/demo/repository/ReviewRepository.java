package com.sahil.demo.repository;

import com.sahil.demo.model.Rating;
import com.sahil.demo.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query("SELECT r From Review r where r.product.Id=:productId")
    public List<Review> getAllProductReview(@Param("productId") Long productId);
}
