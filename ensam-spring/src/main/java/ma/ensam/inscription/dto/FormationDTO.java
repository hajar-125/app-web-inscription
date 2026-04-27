package ma.ensam.inscription.dto;

import jakarta.validation.constraints.*;
import ma.ensam.inscription.entity.Formation;

public class FormationDTO {

    public static class Request {
        @NotBlank(message = "Le titre est obligatoire")
        private String titre;
        @NotBlank(message = "La catégorie est obligatoire")
        private String categorie;
        private String description;
        @NotBlank(message = "La durée est obligatoire")
        private String duree;
        @Min(value = 1)
        private int placesDisponibles;
        @NotBlank
        private String session;
        private Formation.ModeFormation mode;

        public String getTitre()                       { return titre; }
        public void setTitre(String titre)             { this.titre = titre; }
        public String getCategorie()                   { return categorie; }
        public void setCategorie(String categorie)     { this.categorie = categorie; }
        public String getDescription()                 { return description; }
        public void setDescription(String v)           { this.description = v; }
        public String getDuree()                       { return duree; }
        public void setDuree(String duree)             { this.duree = duree; }
        public int getPlacesDisponibles()              { return placesDisponibles; }
        public void setPlacesDisponibles(int v)        { this.placesDisponibles = v; }
        public String getSession()                     { return session; }
        public void setSession(String session)         { this.session = session; }
        public Formation.ModeFormation getMode()       { return mode; }
        public void setMode(Formation.ModeFormation m) { this.mode = m; }
    }

    public static class Response {
        private Long id;
        private String titre, categorie, description, duree, session;
        private int placesDisponibles, placesRestantes;
        private Formation.ModeFormation mode;
        private boolean active;

        public Long getId()                            { return id; }
        public void setId(Long id)                     { this.id = id; }
        public String getTitre()                       { return titre; }
        public void setTitre(String titre)             { this.titre = titre; }
        public String getCategorie()                   { return categorie; }
        public void setCategorie(String categorie)     { this.categorie = categorie; }
        public String getDescription()                 { return description; }
        public void setDescription(String v)           { this.description = v; }
        public String getDuree()                       { return duree; }
        public void setDuree(String duree)             { this.duree = duree; }
        public int getPlacesDisponibles()              { return placesDisponibles; }
        public void setPlacesDisponibles(int v)        { this.placesDisponibles = v; }
        public int getPlacesRestantes()                { return placesRestantes; }
        public void setPlacesRestantes(int v)          { this.placesRestantes = v; }
        public String getSession()                     { return session; }
        public void setSession(String session)         { this.session = session; }
        public Formation.ModeFormation getMode()       { return mode; }
        public void setMode(Formation.ModeFormation m) { this.mode = m; }
        public boolean isActive()                      { return active; }
        public void setActive(boolean active)          { this.active = active; }
    }
}
