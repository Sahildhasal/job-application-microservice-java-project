package com.sahil.job.impl;

import com.sahil.job.clients.CompanyClient;
import com.sahil.job.clients.ReviewClient;
import com.sahil.job.dto.JobDTO;
import com.sahil.job.mapper.Jobmapper;
import com.sahil.job.models.CompanyModel;
import com.sahil.job.models.JobModel;
import com.sahil.job.models.ReviewModel;
import com.sahil.job.repository.JobRepository;
import com.sahil.job.service.JobService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    private CompanyClient companyClient;

    @Autowired
    private ReviewClient reviewClient;

    int attempt = 0;

    @Override
//    @CircuitBreaker(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
//    @Retry(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
//    @RateLimiter(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")
    public List<JobDTO> findAll() {
        System.out.println("Attempt: " + (++attempt));
        List<JobModel> jobs = jobRepository.findAll();

        List<JobDTO> jobDTOS = new ArrayList<>();

        return jobs.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<String> companyBreakerFallback(Exception e) {
        List<String> list = new ArrayList<>();
        list.add("dummy");
        return list;
    }

    @Override
    public JobModel createJob(JobModel job) {
        return jobRepository.save(job);
    }

    private JobDTO convertToDTO(JobModel job) {

        CompanyModel company = companyClient.getCompany(job.getCompanyId());

        List<ReviewModel> reviews = reviewClient.getReview(job.getCompanyId());

        return Jobmapper.mapToJobWithCompanyDTO(job, company, reviews);
    }

    @Override
    public Optional<JobDTO> getJobById(Long id) {
        Optional<JobModel> jobById = jobRepository.findById(id);


        return Optional.of(convertToDTO(jobById.get()));
    }

    public @Nullable Boolean deleteJobById(Long id) {
        Optional<JobDTO> jobById = getJobById(id);

        if(!jobById.isPresent()){
            return false;
        }else {
            jobRepository.deleteById(id);
            return true;
        }
    }

    public Boolean updateJobById(JobModel updatedJob, Long id) {
        Optional<JobDTO> jobById = getJobById(id);

        if(jobById.isPresent()){
            JobModel job  = new JobModel();
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setMaxSalary(updatedJob.getMaxSalary());
            job.setLocation(updatedJob.getLocation());
            jobRepository.save(job);
            return true;
        }
        else {
            return false;
        }
    }
}
