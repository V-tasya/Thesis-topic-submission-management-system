package com.example.demo.repositories;

import com.example.demo.models.Klasa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 * Repository interface for managing Class entities,
 * providing standard CRUD operations for student groups.
 */
@Repository
public interface KlasaRepository extends JpaRepository<Klasa, Integer> {
}
