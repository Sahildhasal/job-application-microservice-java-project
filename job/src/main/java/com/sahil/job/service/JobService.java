package com.sahil.job.service;

import com.sahil.job.dto.JobDTO;
import com.sahil.job.models.JobModel;

import java.util.List;
import java.util.Optional;

public interface JobService {

    List<JobDTO> findAll();

    JobModel createJob(JobModel job);

    Optional<JobDTO> getJobById(Long id);

    Boolean deleteJobById(Long id);

    Boolean updateJobById(JobModel job , Long id);
}
