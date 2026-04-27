package ma.ensam.inscription.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inscriptions")
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroDossier;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "formation_id", nullable = false)
    private Formation formation;

    @Column(columnDefinition = "TEXT")
    private String motivation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutInscription statut = StatutInscription.EN_ATTENTE;

    private LocalDateTime dateInscription;

    @PrePersist
    protected void onCreate() {
        dateInscription = LocalDateTime.now();
        if (numeroDossier == null) {
            numeroDossier = "ENS-" + (10000 + (int)(Math.random() * 90000));
        }
    }

    public enum StatutInscription { EN_ATTENTE, VALIDEE, REFUSEE }

    public Inscription() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String numeroDossier, motivation;
        private Etudiant etudiant;
        private Formation formation;
        private StatutInscription statut = StatutInscription.EN_ATTENTE;

        public Builder id(Long id)                      { this.id = id; return this; }
        public Builder numeroDossier(String v)          { this.numeroDossier = v; return this; }
        public Builder etudiant(Etudiant v)             { this.etudiant = v; return this; }
        public Builder formation(Formation v)           { this.formation = v; return this; }
        public Builder motivation(String v)             { this.motivation = v; return this; }
        public Builder statut(StatutInscription v)      { this.statut = v; return this; }

        public Inscription build() {
            Inscription i = new Inscription();
            i.id = id; i.numeroDossier = numeroDossier; i.etudiant = etudiant;
            i.formation = formation; i.motivation = motivation; i.statut = statut;
            return i;
        }
    }

    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }
    public String getNumeroDossier()                 { return numeroDossier; }
    public void setNumeroDossier(String v)           { this.numeroDossier = v; }
    public Etudiant getEtudiant()                    { return etudiant; }
    public void setEtudiant(Etudiant etudiant)       { this.etudiant = etudiant; }
    public Formation getFormation()                  { return formation; }
    public void setFormation(Formation formation)    { this.formation = formation; }
    public String getMotivation()                    { return motivation; }
    public void setMotivation(String motivation)     { this.motivation = motivation; }
    public StatutInscription getStatut()             { return statut; }
    public void setStatut(StatutInscription statut)  { this.statut = statut; }
    public LocalDateTime getDateInscription()        { return dateInscription; }
    public void setDateInscription(LocalDateTime v)  { this.dateInscription = v; }
}
