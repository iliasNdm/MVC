package org.example.examen_blanc.dao.entities;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private StatusInscription statut;

    private double prix;

    @ManyToOne
    private Session session;

    @ManyToOne
    private Invite invite;
}