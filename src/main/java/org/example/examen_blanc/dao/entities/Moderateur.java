package org.example.examen_blanc.dao.entities;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moderateur extends Participant {
    private String specialite;

}
