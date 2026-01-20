package com.sahil.company.service;

import com.sahil.company.dto.ReviewMessage;
import com.sahil.company.models.CompanyModel;

import java.util.List;
import java.util.Optional;

public interface CompanyService {

    List<CompanyModel> findAll();

    CompanyModel createCompany(CompanyModel company);

    Optional<CompanyModel> getCompanyById(Long id);

    Boolean deleteCompanyById(Long id);

    Boolean updateCompanyById(CompanyModel company , Long id);

    public void updateCompanyRating(ReviewMessage reviewMessage);
}
