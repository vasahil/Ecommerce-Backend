package com.sahil.demo.ServiceImpl;

import com.sahil.demo.Exception.ProductException;
import com.sahil.demo.model.Product;
import com.sahil.demo.model.Rating;
import com.sahil.demo.model.User;
import com.sahil.demo.repository.ProductRepository;
import com.sahil.demo.repository.RatingRepository;
import com.sahil.demo.request.RatingRequest;
import com.sahil.demo.service.ProductService;
import com.sahil.demo.service.RatingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    private RatingRepository ratingRepository;
    private ProductService productService;

    public RatingServiceImpl(RatingRepository ratingRepository,
     ProductService productService){
        this.ratingRepository = ratingRepository;
        this.productService = productService;
    }


    @Override
    public Rating createRating(RatingRequest req, User user) throws ProductException {
        Product product = productService.findProductById(req.getProductId());

        Rating rating = new Rating();
        rating.setProduct(product);
        rating.setUser(user);
        rating.setRating(req.getRating());
        rating.setCreatedAt(LocalDateTime.now());
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getProductsRating(Long productId) {

        return ratingRepository.getAllProductRating(productId);
    }
}
