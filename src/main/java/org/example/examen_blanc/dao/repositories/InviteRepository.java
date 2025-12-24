package org.example.examen_blanc.dao.repositories;

import org.example.examen_blanc.dao.entities.Invite;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InviteRepository extends JpaRepository<Invite, Integer> {
}
