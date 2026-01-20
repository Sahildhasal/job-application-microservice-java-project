package com.sahil.company.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="company")
@Data
public class CompanyModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double rating;
//    @OneToMany(mappedBy = "company")
//    @JsonIgnore
//    private List<JobModel> jobs;
//
//    @OneToMany(mappedBy = "company",
//            cascade = CascadeType.ALL,
//            orphanRemoval = true)
//    @JsonIgnore
//    private List<ReviewModel> review;

}
