package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscriptionRepository extends JpaRepository<Inscription, Integer> {
}
