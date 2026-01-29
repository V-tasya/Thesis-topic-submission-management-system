package com.example.demo.repositories;

import com.example.demo.models.Pracownik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PracownikRepository extends JpaRepository<Pracownik, Integer> {
    Optional<Pracownik> findByEmail(String email);
}
