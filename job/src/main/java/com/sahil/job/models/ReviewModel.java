package com.sahil.job.models;

import lombok.Data;

@Data
public class ReviewModel {

    private Long id;

    private String title;

    private String description;

    private double rating;
}
