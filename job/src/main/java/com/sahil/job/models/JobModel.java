package com.sahil.job.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="job")
@Data
public class JobModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private String title;

    private String minSalary;

    private String maxSalary;

    private String location;

    private Long companyId;

}
