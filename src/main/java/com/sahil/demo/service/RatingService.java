package com.sahil.demo.service;

import com.sahil.demo.Exception.ProductException;
import com.sahil.demo.model.Rating;
import com.sahil.demo.model.User;
import com.sahil.demo.request.RatingRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RatingService {

    public Rating createRating(RatingRequest req, User user) throws ProductException;

    public List<Rating> getProductsRating(Long productId);
}
