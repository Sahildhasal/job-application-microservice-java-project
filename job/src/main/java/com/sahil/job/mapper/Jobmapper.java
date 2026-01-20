package com.sahil.job.mapper;

import com.sahil.job.dto.JobDTO;
import com.sahil.job.models.CompanyModel;
import com.sahil.job.models.JobModel;
import com.sahil.job.models.ReviewModel;

import java.util.List;

public class Jobmapper {

    public static JobDTO mapToJobWithCompanyDTO(JobModel job, CompanyModel company, List<ReviewModel> reviews) {
        JobDTO jobWithCompanyDTO = new JobDTO();

        jobWithCompanyDTO.setId(job.getId());
        jobWithCompanyDTO.setDescription(job.getDescription());
        jobWithCompanyDTO.setTitle(job.getTitle());
        jobWithCompanyDTO.setMinSalary(job.getMinSalary());
        jobWithCompanyDTO.setMaxSalary(job.getMaxSalary());
        jobWithCompanyDTO.setLocation(job.getLocation());
        jobWithCompanyDTO.setCompany(company);
        jobWithCompanyDTO.setReviews(reviews);

        return jobWithCompanyDTO;
    }
}
