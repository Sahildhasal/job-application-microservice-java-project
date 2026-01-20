package com.sahil.review.models;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name="review")
@Data
public class ReviewModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private double rating;

    private Long companyId;
}
