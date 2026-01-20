package com.sahil.review.controllers;

import com.sahil.review.impl.ReviewServiceImpl;
import com.sahil.review.messaging.ReviewMessageProducer;
import com.sahil.review.models.ReviewModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewServiceImpl reviewService;

    @Autowired
    private ReviewMessageProducer reviewMessageProducer;

    @GetMapping("/get")
    public ResponseEntity<List<ReviewModel>> getAllReviews(@RequestParam Long companyId){
        List<ReviewModel> reviews = reviewService.findReviewsByCompanyId(companyId);
        return reviews.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(reviews);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewModel> getReviewById(@PathVariable Long id){
        Optional<ReviewModel> reviewById = reviewService.getReviewById(id);
        return reviewById.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.noContent().build());

//        if(reviewById.isPresent()){
//            return ResponseEntity.ok(reviewById.get());
//        }
//        else {
//            return ResponseEntity.noContent().build();
//        }
    }

    @PostMapping
    public ResponseEntity<String> addReview(@RequestParam Long companyId, @RequestBody ReviewModel review){
        boolean isReviewAdded = reviewService.addReview(review, companyId);
        if(isReviewAdded){
            reviewMessageProducer.sendMessage(review);
           return ResponseEntity.ok("Review added successfully");
        }
        else {
           return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReviewById(@PathVariable Long id){
        Boolean deleted = reviewService.deleteReviewById(id);
        if (Boolean.TRUE.equals(deleted)) {
            return ResponseEntity.ok("✅ Review deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Review not found with id: " + id);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateReviewById(@RequestBody ReviewModel review, @PathVariable Long id){
        Boolean isReviewUpdate = reviewService.updateReviewById(review, id);

        if(isReviewUpdate){
            return ResponseEntity.ok("✅ Review Updated successfully.");
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Review not found with id: " + review.getId());
        }

    }

    @GetMapping("/averageRating")
    public Double getAverageReview(@RequestParam Long companyId) {
        List<ReviewModel> reviews = reviewService.findReviewsByCompanyId(companyId);
        return reviews.stream().mapToDouble(ReviewModel::getRating).average().orElse(0.0);
    }

}
