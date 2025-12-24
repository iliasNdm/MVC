package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Integer> {
}