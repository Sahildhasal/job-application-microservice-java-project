package com.sahil.company.messaging;

import com.sahil.company.dto.ReviewMessage;
import com.sahil.company.service.CompanyService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewMessageConsumer {

    @Autowired
    private CompanyService companyService;

    @RabbitListener(queues = "companyRatingQueue")
    public void consumeMessage(ReviewMessage reviewMessage) {
        System.out.println("Sahil: " + reviewMessage);
        companyService.updateCompanyRating(reviewMessage);
    }
}
