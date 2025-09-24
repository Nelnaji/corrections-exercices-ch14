package be.cfitech.demo.correctionsexercicesspring;

import be.cfitech.demo.correctionsexercicesspring.bll.service.PersonneService;
import be.cfitech.demo.correctionsexercicesspring.dal.repository.PersonneRepository;
import be.cfitech.demo.correctionsexercicesspring.dl.entity.Personne;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class CorrectionExercicesSpringApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(CorrectionExercicesSpringApplication.class, args);
        PersonneService personneService = context.getBean(PersonneService.class);


        // testPersonnes(personneService);
    }


    private static void testPersonnes(PersonneService personneService) {

        // Attention pour que ce code fonctionne assurez vous d'avoir tout setup correctement.


        System.out.println("Test des Personnes ");

        // Créer des personnes
        Personne nel = new Personne("Naji", "Nel", "nel@email.com", 25);
        Personne marc = new Personne("Myer", "Marc", "marc@email.com", 30);
        Personne ana = new Personne("Montana", "Ana", "ana@email.com", 28);


        // Sauvegarder (pas besoin de réattribuer si pas besoins de l'ID)
        //                personneService.sauvegarder(nel);
        //                personneService.sauvegarder(marc);
        //                personneService.sauvegarder(ana);



        // Pour avoir accès aux IDS je stock ce que j'ai sauvegarder dans la variable créer.
        nel = personneService.sauvegarder(nel);
        marc = personneService.sauvegarder(marc);
        ana = personneService.sauvegarder(ana);


        // ou faire ceci :  Personne nel = personneService.sauvegarder(new Personne("Naji", "Nel", "nel@email.com", 25));

        System.out.println("Personnes créées avec succès !");


        // Chercher une personne par ID
        Optional<Personne> personneOpt = personneService.trouverParId(nel.getId());


        personneOpt.ifPresent(personne -> System.out.println("Personne trouvée : " + personne));
        if(personneOpt.isEmpty()){
            // je fait des choses si pas present
            System.out.println("NOON rien n'a été trouvé");
        }

        // Chercher une personne par ID - ici qui n'existe pas pour tester
        Optional<Personne> personneOpt2 = personneService.trouverParId(99L);

        // deux lambda ( (present) -> fait, (pas present) -> fait)
        personneOpt2.ifPresentOrElse(personne -> System.out.println("Personne trouvée : " + personne), () ->
        System.out.println("L'id n'existe pas"));



        // Récupérer toutes les personnes
        List<Personne> personnes = personneService.obtenirToutes();
        System.out.println("Nombre total de personnes : " + personnes.size());

        // afficher chaque personne
        personnes.forEach(System.out::println);


    }
}

