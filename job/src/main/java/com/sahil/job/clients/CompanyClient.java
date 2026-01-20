package com.sahil.job.clients;

import com.sahil.job.models.CompanyModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COMPANY-SERVICE",
            url = "${company-service.url}")
public interface CompanyClient {

    @GetMapping("/companies/{id}")
    CompanyModel getCompany(@PathVariable("id") Long id);
}
