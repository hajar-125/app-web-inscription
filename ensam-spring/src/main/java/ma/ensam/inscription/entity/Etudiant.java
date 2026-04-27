package ma.ensam.inscription.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Le CIN est obligatoire")
    @Column(unique = true)
    private String cin;

    private String telephone;
    private LocalDate dateNaissance;
    private String adresse;

    @NotBlank(message = "Le niveau d'études est obligatoire")
    private String niveauEtudes;

    @JsonIgnore
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;

    public Etudiant() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String prenom, nom, email, cin, telephone, adresse, niveauEtudes;
        private LocalDate dateNaissance;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder prenom(String v) {
            this.prenom = v;
            return this;
        }

        public Builder nom(String v) {
            this.nom = v;
            return this;
        }

        public Builder email(String v) {
            this.email = v;
            return this;
        }

        public Builder cin(String v) {
            this.cin = v;
            return this;
        }

        public Builder telephone(String v) {
            this.telephone = v;
            return this;
        }

        public Builder adresse(String v) {
            this.adresse = v;
            return this;
        }

        public Builder niveauEtudes(String v) {
            this.niveauEtudes = v;
            return this;
        }

        public Builder dateNaissance(LocalDate v) {
            this.dateNaissance = v;
            return this;
        }

        public Etudiant build() {
            Etudiant e = new Etudiant();
            e.id = id;
            e.prenom = prenom;
            e.nom = nom;
            e.email = email;
            e.cin = cin;
            e.telephone = telephone;
            e.adresse = adresse;
            e.niveauEtudes = niveauEtudes;
            e.dateNaissance = dateNaissance;
            return e;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate v) {
        this.dateNaissance = v;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getNiveauEtudes() {
        return niveauEtudes;
    }

    public void setNiveauEtudes(String v) {
        this.niveauEtudes = v;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }

    public void setInscriptions(List<Inscription> i) {
        this.inscriptions = i;
    }
}
