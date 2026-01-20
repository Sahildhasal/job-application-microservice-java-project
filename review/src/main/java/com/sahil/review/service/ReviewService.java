package com.sahil.review.service;


import com.sahil.review.models.ReviewModel;

import java.util.List;
import java.util.Optional;

public interface ReviewService {

    List<ReviewModel> findReviewsByCompanyId(Long companyId);

    boolean addReview(ReviewModel review, Long companyId);

    Optional<ReviewModel> getReviewById(Long id);

    Boolean deleteReviewById(Long id);

    Boolean updateReviewById(ReviewModel review , Long id);
}
