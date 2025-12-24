package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalleRepository extends JpaRepository<Salle, Integer> {
}