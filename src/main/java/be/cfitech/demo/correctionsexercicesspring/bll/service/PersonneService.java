package be.cfitech.demo.correctionsexercicesspring.bll.service;

import be.cfitech.demo.correctionsexercicesspring.dal.repository.PersonneRepository;
import be.cfitech.demo.correctionsexercicesspring.dl.entity.Personne;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class PersonneService {
    private final PersonneRepository personneRepository;

    public PersonneService(PersonneRepository personneRepository) {
        this.personneRepository = personneRepository;
    }

    public Personne sauvegarder(Personne personne) {
        return personneRepository.save(personne);
    }

    public List<Personne> obtenirToutes() {
        return personneRepository.findAll();
    }

    public Optional<Personne> trouverParId(Long id) {
        return personneRepository.findById(id);
    }

    public void supprimer(Long id) {
        personneRepository.deleteById(id);
    }

    public Personne obtenirPersonneParId(Long id) {
        return personneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Langue " + id + " introuvable"));
    }


    public long compter() {
        return personneRepository.count();
    }

}
