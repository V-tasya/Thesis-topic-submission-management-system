package com.example.demo.repositories;

import com.example.demo.models.Pracownik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
/**
 * Repository interface for Employees entities,
 * including custom methods for retrieving staff members by their email address.
 */
@Repository
public interface PracownikRepository extends JpaRepository<Pracownik, Integer> {
    Optional<Pracownik> findByEmail(String email);
}
