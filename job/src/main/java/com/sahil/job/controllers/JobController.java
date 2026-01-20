package com.sahil.job.controllers;

import com.sahil.job.dto.JobDTO;
import com.sahil.job.impl.JobServiceImpl;
import com.sahil.job.models.JobModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobServiceImpl jobService;

    @GetMapping("/get")
    public ResponseEntity<List<JobDTO>> findJob(){
        List<JobDTO> jobs = jobService.findAll();
        return jobs.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(jobs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<JobDTO>> getJobById(@PathVariable Long id){
        Optional<JobDTO> jobById = jobService.getJobById(id);

        System.out.println(jobById);
        if(jobById.isPresent()){
        return ResponseEntity.ok(jobById);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<JobModel> createJob(@RequestBody JobModel job){
        return ResponseEntity.ok(jobService.createJob(job));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id){
        Boolean deleted = jobService.deleteJobById(id);
        if (deleted) {
            return ResponseEntity.ok("✅ Job deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Job not found with id: " + id);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateJobById(@RequestBody JobModel job, @PathVariable Long id){
        Boolean isJobUpdate = jobService.updateJobById(job, id);

        if(isJobUpdate){
            return ResponseEntity.ok("✅ Job Updated successfully.");
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Job not found with id: " + job.getId());
        }

    }

}
