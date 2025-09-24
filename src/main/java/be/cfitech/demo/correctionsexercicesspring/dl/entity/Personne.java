package be.cfitech.demo.correctionsexercicesspring.dl.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@ToString(exclude = "enfant")
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "personnes")
public class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(nullable = false, length = 81)
    private String nom;

    @Column(nullable = false, length = 123)
    private String prenom;

    @Column(nullable = false, unique = true) // par defaut longueur 255
    private String email;

     @OneToMany
     private List<Enfant> enfants;

    // par defaut nullable true;
    private int age = 0;

    public Personne(String nom, String prenom, String email, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", enfants=" + enfants +
                ", age=" + age +
                '}';
    }
}
