package com.sahil.company.impl;

import com.sahil.company.clients.ReviewClient;
import com.sahil.company.dto.ReviewMessage;
import com.sahil.company.models.CompanyModel;
import com.sahil.company.repository.CompanyRepository;
import com.sahil.company.service.CompanyService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ReviewClient reviewClient;

    @Override
    public List<CompanyModel> findAll() {
        return companyRepository.findAll();
    }

    @Override
    public CompanyModel createCompany(CompanyModel company) {
        return companyRepository.save(company);
    }

    @Override
    public Optional<CompanyModel> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    public @Nullable Boolean deleteCompanyById(Long id) {
        Optional<CompanyModel> companyById = getCompanyById(id);

        if(!companyById.isPresent()){
            return false;
        }else {
            companyRepository.deleteById(id);
            return true;
        }
    }

    public Boolean updateCompanyById(CompanyModel updatedCompany, Long id) {
        Optional<CompanyModel> companyById = getCompanyById(id);

        if(companyById.isPresent()){
            CompanyModel company = companyById.get();
            company.setDescription(updatedCompany.getDescription());
            company.setName(updatedCompany.getName());
//            company.setJobs(updatedCompany.getJobs());
            companyRepository.save(company);
                return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void updateCompanyRating(ReviewMessage reviewMessage) {
        System.out.println("review message description " + reviewMessage.getDescription());

        Optional<CompanyModel> company = companyRepository.findById(reviewMessage.getCompanyId());

        Double averageRatingForCompany = reviewClient.getAverageRatingForCompany(reviewMessage.getCompanyId());

        if(company.isPresent()){
            CompanyModel existingCompany = company.get(); // Extract the object
            existingCompany.setRating(averageRatingForCompany);

            // Pass the extracted object, NOT the Optional
            companyRepository.save(existingCompany);
        }
    }
}
