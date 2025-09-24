package be.cfitech.demo.correctionsexercicesspring.dl.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity

@Table(name = "humains")
public class Enfant {
    public Enfant() {
    }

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

    // par defaut nullable true;
    private int age = 0;

    public Enfant(String nom, String prenom, String email, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.age = age;
    }


    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }


}
