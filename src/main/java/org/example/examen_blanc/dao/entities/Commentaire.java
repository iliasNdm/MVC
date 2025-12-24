package org.example.examen_blanc.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;

    @Column(length = 2000)
    private String contenu;

    private int likes;

    @ManyToOne
    private Conference conference;

    @ManyToOne
    private Participant auteur;
}
