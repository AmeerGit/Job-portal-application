package com.easybytes.section7.repository;

import com.easybytes.section7.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}