package com.sahil.review.impl;

import com.sahil.review.models.ReviewModel;
import com.sahil.review.repository.ReviewRepository;
import com.sahil.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

//    @Autowired
//    private CompanyServiceImpl companyService;

    @Override
    public List<ReviewModel> findReviewsByCompanyId(Long companyId) {
        return reviewRepository.findReviewsByCompanyId(companyId);
    }

    @Override
    public boolean addReview(ReviewModel review, Long companyId) {

//        Optional<CompanyModel> company = companyService.getCompanyById(companyId);

        if(companyId != null && review != null){
            review.setCompanyId(companyId);
            reviewRepository.save(review);
            return true;
        }else {
            return false;
        }
    }

    @Override
    public Optional<ReviewModel> getReviewById(Long id) {

        return reviewRepository.findById(id);

//        List<ReviewModel> reviewsByCompanyId = reviewRepository.findReviewsByCompanyId(companyId);

//        return reviewsByCompanyId.stream().filter((review) -> review.getId().equals(id))
//                .findFirst();
    }

    @Transactional
    public Boolean deleteReviewById(Long id) {
        Optional<ReviewModel> review = reviewRepository.findById(id);

        if(review.isPresent()){
            reviewRepository.deleteById(id);
            return true;
        }
        else {
            return false;
        }

//        ReviewModel review  = reviewRepository.findByIdAndCompanyId(id, companyId);
//
//        if(review == null){
//            return false;
//        }
//
//        CompanyModel company = review.getCompany();
//
//        return company.getReview().remove(review);
    }

    public Boolean updateReviewById(ReviewModel updatedReview, Long id) {
        Optional<ReviewModel> review = reviewRepository.findById(id);
        if(review.isPresent()){
            review.get().setTitle(updatedReview.getTitle());
            review.get().setDescription(updatedReview.getDescription());
            review.get().setRating(updatedReview.getRating());
            review.get().setCompanyId(updatedReview.getCompanyId());
            reviewRepository.save(review.get());
            return true;
        }
        else {
            return false;
        }
    }
}
