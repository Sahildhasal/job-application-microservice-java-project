package com.sahil.job.dto;

import com.sahil.job.models.CompanyModel;
import com.sahil.job.models.ReviewModel;
import lombok.Data;

import java.util.List;

@Data
public class JobDTO {

    private Long id;

    private String description;

    private String title;

    private String minSalary;

    private String maxSalary;

    private String location;

    private CompanyModel company;

    private List<ReviewModel> reviews;
}
