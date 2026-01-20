package com.sahil.review.repository;

import com.sahil.review.models.ReviewModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewModel, Long> {
    List<ReviewModel> findReviewsByCompanyId(Long companyId);

    ReviewModel findByIdAndCompanyId(Long id, Long companyId);
}
