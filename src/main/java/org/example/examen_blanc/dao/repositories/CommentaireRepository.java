package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentaireRepository extends JpaRepository<Commentaire, Integer> {
}
