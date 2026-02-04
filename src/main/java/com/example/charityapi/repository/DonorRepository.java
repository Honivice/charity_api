package com.example.charityapi.repository;

import com.example.charityapi.model.donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonorRepository extends JpaRepository<donor, Long> {
}
