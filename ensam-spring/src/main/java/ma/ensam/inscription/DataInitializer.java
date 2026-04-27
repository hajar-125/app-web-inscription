package ma.ensam.inscription;

import ma.ensam.inscription.dto.FormationDTO;
import ma.ensam.inscription.entity.Etudiant;
import ma.ensam.inscription.entity.Formation;
import ma.ensam.inscription.service.EtudiantService;
import ma.ensam.inscription.service.FormationService;
import ma.ensam.inscription.service.InscriptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final FormationService formationService;
    private final EtudiantService  etudiantService;
    private final InscriptionService inscriptionService;

    public DataInitializer(FormationService formationService,
                           EtudiantService etudiantService,
                           InscriptionService inscriptionService) {
        this.formationService    = formationService;
        this.etudiantService     = etudiantService;
        this.inscriptionService  = inscriptionService;
    }

    @Override
    public void run(String... args) {
        log.info("=== Initialisation des données de démonstration ===");

        Formation f1 = formationService.create(build("Lean Manufacturing & Six Sigma",
            "Génie Industriel", "Optimisez les processus industriels avec Lean et Six Sigma.",
            "3 mois", 20, "Septembre 2025", Formation.ModeFormation.PRESENTIEL));

        Formation f2 = formationService.create(build("Développement Web Full-Stack",
            "Informatique", "HTML, CSS, JavaScript, Node.js, bases de données.",
            "4 mois", 15, "Octobre 2025", Formation.ModeFormation.HYBRIDE));

        Formation f3 = formationService.create(build("Gestion de Projets Agile",
            "Management", "Scrum, Kanban, Prince2. Certifications PMP & PMI.",
            "2 mois", 25, "Janvier 2026", Formation.ModeFormation.DISTANCE));

        Formation f4 = formationService.create(build("Data Science & Intelligence Artificielle",
            "Informatique", "Python, machine learning, deep learning et déploiement de modèles.",
            "5 mois", 12, "Septembre 2025", Formation.ModeFormation.HYBRIDE));

        formationService.create(build("Cybersécurité & Réseaux",
            "Informatique", "Sécurisation des SI, protocoles réseau, ethical hacking.",
            "4 mois", 15, "Mars 2026", Formation.ModeFormation.PRESENTIEL));

        formationService.create(build("Énergies Renouvelables",
            "Énergie", "Solaire, éolien, stockage d'énergie et réseaux électriques.",
            "3 mois", 20, "Octobre 2025", Formation.ModeFormation.PRESENTIEL));

        // Étudiants
        Etudiant e1 = etudiantService.create(Etudiant.builder()
            .prenom("Yassine").nom("Benali").email("yassine.benali@email.com")
            .cin("AB123456").telephone("0661234567").niveauEtudes("Bac+5")
            .dateNaissance(LocalDate.of(1998, 3, 15)).adresse("Meknès, Maroc").build());

        Etudiant e2 = etudiantService.create(Etudiant.builder()
            .prenom("Fatima").nom("Ouazzani").email("f.ouazzani@email.com")
            .cin("CD789012").telephone("0677654321").niveauEtudes("Bac+3")
            .dateNaissance(LocalDate.of(2000, 7, 22)).adresse("Fès, Maroc").build());

        Etudiant e3 = etudiantService.create(Etudiant.builder()
            .prenom("Karim").nom("Tazi").email("k.tazi@email.com")
            .cin("EF345678").telephone("0655111222").niveauEtudes("Bac+2")
            .dateNaissance(LocalDate.of(2001, 11, 5)).adresse("Rabat, Maroc").build());

        // Inscriptions
        var i1 = inscriptionService.inscrire(e1.getId(), f1.getId(),
            "Je souhaite acquérir des compétences Lean pour optimiser les processus.");
        inscriptionService.valider(i1.getId());

        inscriptionService.inscrire(e2.getId(), f2.getId(),
            "Passionnée par le développement web, cette formation correspond à mon projet professionnel.");

        inscriptionService.inscrire(e3.getId(), f4.getId(),
            "L'IA est l'avenir, je souhaite me spécialiser dans ce domaine.");

        log.info("=== Données initialisées avec succès ! ===");
    }

    private FormationDTO.Request build(String titre, String cat, String desc,
                                       String duree, int places, String session,
                                       Formation.ModeFormation mode) {
        FormationDTO.Request dto = new FormationDTO.Request();
        dto.setTitre(titre);
        dto.setCategorie(cat);
        dto.setDescription(desc);
        dto.setDuree(duree);
        dto.setPlacesDisponibles(places);
        dto.setSession(session);
        dto.setMode(mode);
        return dto;
    }
}
