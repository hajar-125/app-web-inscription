package ma.ensam.inscription.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
@Table(name = "formations")
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Column(nullable = false)
    private String titre;

    @NotBlank(message = "La catégorie est obligatoire")
    private String categorie;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "La durée est obligatoire")
    private String duree;

    @Min(value = 1)
    private int placesDisponibles;

    @NotBlank(message = "La session est obligatoire")
    private String session;

    @Enumerated(EnumType.STRING)
    private ModeFormation mode;

    private boolean active = true;

    @JsonIgnore
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;

    public enum ModeFormation { PRESENTIEL, DISTANCE, HYBRIDE }

    public Formation() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String titre, categorie, description, duree, session;
        private int placesDisponibles;
        private ModeFormation mode;
        private boolean active = true;

        public Builder id(Long id)              { this.id = id; return this; }
        public Builder titre(String v)          { this.titre = v; return this; }
        public Builder categorie(String v)      { this.categorie = v; return this; }
        public Builder description(String v)    { this.description = v; return this; }
        public Builder duree(String v)          { this.duree = v; return this; }
        public Builder placesDisponibles(int v) { this.placesDisponibles = v; return this; }
        public Builder session(String v)        { this.session = v; return this; }
        public Builder mode(ModeFormation v)    { this.mode = v; return this; }
        public Builder active(boolean v)        { this.active = v; return this; }

        public Formation build() {
            Formation f = new Formation();
            f.id = id; f.titre = titre; f.categorie = categorie;
            f.description = description; f.duree = duree;
            f.placesDisponibles = placesDisponibles; f.session = session;
            f.mode = mode; f.active = active;
            return f;
        }
    }

    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }
    public String getTitre()                     { return titre; }
    public void setTitre(String titre)           { this.titre = titre; }
    public String getCategorie()                 { return categorie; }
    public void setCategorie(String categorie)   { this.categorie = categorie; }
    public String getDescription()               { return description; }
    public void setDescription(String v)         { this.description = v; }
    public String getDuree()                     { return duree; }
    public void setDuree(String duree)           { this.duree = duree; }
    public int getPlacesDisponibles()            { return placesDisponibles; }
    public void setPlacesDisponibles(int v)      { this.placesDisponibles = v; }
    public String getSession()                   { return session; }
    public void setSession(String session)       { this.session = session; }
    public ModeFormation getMode()               { return mode; }
    public void setMode(ModeFormation mode)      { this.mode = mode; }
    public boolean isActive()                    { return active; }
    public void setActive(boolean active)        { this.active = active; }
    public List<Inscription> getInscriptions()   { return inscriptions; }
    public void setInscriptions(List<Inscription> i) { this.inscriptions = i; }
}
