package org.example.examen_blanc.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Conference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titre;
    private LocalDate date;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    @Column(length = 2000)
    private String description;

    @ManyToOne
    private Session session;

    @ManyToOne
    private Speaker speaker;

    @OneToMany(mappedBy = "conference")
    private List<Commentaire> commentaires;
}