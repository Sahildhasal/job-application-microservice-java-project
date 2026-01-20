package com.sahil.company.controllers;

import com.sahil.company.impl.CompanyServiceImpl;
import com.sahil.company.models.CompanyModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyServiceImpl companyService;

    @GetMapping("/get")
    public ResponseEntity<List<CompanyModel>> getAllCompanies(){
        System.out.println("sahil reached");
        List<CompanyModel> companies = companyService.findAll();
        return companies.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(companies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<CompanyModel>> getCompanyById(@PathVariable Long id){
        Optional<CompanyModel> companyById = companyService.getCompanyById(id);
        if(companyById.isPresent()){
        return ResponseEntity.ok(companyById);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<CompanyModel> createCompany(@RequestBody CompanyModel company){
        return ResponseEntity.ok(companyService.createCompany(company));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompanyById(@PathVariable Long id){
        Boolean deleted = companyService.deleteCompanyById(id);
        if (deleted) {
            return ResponseEntity.ok("✅ Company deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Company not found with id: " + id);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompanyById(@RequestBody CompanyModel company, @PathVariable Long id){
        Boolean isCompanyUpdate = companyService.updateCompanyById(company, id);

        if(isCompanyUpdate){
            return ResponseEntity.ok("✅ Company Updated successfully.");
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Company not found with id: " + company.getId());
        }

    }

}
