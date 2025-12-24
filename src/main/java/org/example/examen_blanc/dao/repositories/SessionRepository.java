package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Integer> {
}