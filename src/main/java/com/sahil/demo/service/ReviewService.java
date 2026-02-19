package com.sahil.demo.service;

import com.sahil.demo.Exception.ProductException;
import com.sahil.demo.model.Rating;
import com.sahil.demo.model.Review;
import com.sahil.demo.model.User;
import com.sahil.demo.request.RatingRequest;
import com.sahil.demo.request.ReviewRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReviewService {

    public Review createReview(ReviewRequest req, User user) throws ProductException;

    public List<Review> getAllReview(Long productId);
}
