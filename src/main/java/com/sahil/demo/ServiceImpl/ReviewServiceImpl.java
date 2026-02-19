package com.sahil.demo.ServiceImpl;

import com.sahil.demo.Exception.ProductException;
import com.sahil.demo.model.Product;
import com.sahil.demo.model.Review;
import com.sahil.demo.model.User;
import com.sahil.demo.repository.ProductRepository;
import com.sahil.demo.repository.ReviewRepository;
import com.sahil.demo.request.ReviewRequest;
import com.sahil.demo.service.ProductService;
import com.sahil.demo.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private ReviewRepository reviewRepository;
    private ProductService productService;
    private ProductRepository productRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
     ProductService productService,
     ProductRepository productRepository) {

        this.reviewRepository = reviewRepository;
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @Override
    public Review createReview(ReviewRequest req, User user) throws ProductException {
        Product product = productService.findProductById(req.getProductId());

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setReview(req.getReview());

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getAllReview(Long productId) {
        return reviewRepository.getAllProductReview(productId);
    }
}
