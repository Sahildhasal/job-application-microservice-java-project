package com.sahil.job.clients;

import com.sahil.job.models.ReviewModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "REVIEW-SERVICE",
            url = "${review-service.url}")
public interface ReviewClient {

    @GetMapping("/reviews/get")
    List<ReviewModel> getReview(@RequestParam("companyId") Long companyId);
}
