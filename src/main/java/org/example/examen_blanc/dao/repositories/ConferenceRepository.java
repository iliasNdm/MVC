package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConferenceRepository extends JpaRepository<Conference, Integer> {
    List<Conference> findBySpeakerId(Integer speakerId);
}