package org.example.examen_blanc.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @ManyToOne
    private Salle salle;

    @ManyToOne
    private Moderateur moderateur;

    @OneToMany(mappedBy = "session")
    private List<Conference> conferences;
}
