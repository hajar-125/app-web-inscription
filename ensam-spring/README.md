# Application Web – Inscription à une Formation à l'ENSAM
### Projet 8 · Virtualisation & Architectures Logicielles Distribuées
### Présentation : Mardi 28 Avril 2025 · 09h · Salle 9

---

## 🏗️ Architecture du Projet

```
┌─────────────────────┐      REST/HTTP       ┌──────────────────────┐
│   Frontend (HTML)   │ ←─────────────────→  │  Spring Boot API     │
│   CSS + JavaScript  │    JSON / localhost   │  Port 8080           │
└─────────────────────┘                       └──────────┬───────────┘
                                                         │ JPA
                                                ┌────────▼────────┐
                                                │   Base H2       │
                                                │  (en mémoire)   │
                                                └─────────────────┘
```

---

## 📦 Technologies

| Couche | Technologie |
|--------|------------|
| Backend | **Spring Boot 3.2** |
| ORM | **Spring Data JPA + Hibernate** |
| Base de données | **H2** (in-memory, pour démo) |
| Validation | **Spring Validation (Bean Validation)** |
| Réduction code | **Lombok** |
| Build | **Maven** |
| Frontend | HTML5 + CSS3 + JavaScript Vanilla |
| Java | **Java 17** |

---

## 🗂️ Structure des packages

```
ma.ensam.inscription/
├── InscriptionApplication.java     ← Point d'entrée Spring Boot
├── DataInitializer.java            ← Données de démo au démarrage
├── entity/
│   ├── Formation.java              ← Entité JPA Formation
│   ├── Etudiant.java               ← Entité JPA Étudiant
│   └── Inscription.java            ← Entité JPA Inscription (@ManyToOne)
├── repository/
│   ├── FormationRepository.java    ← JpaRepository + requêtes JPQL
│   ├── EtudiantRepository.java     ← JpaRepository
│   └── InscriptionRepository.java  ← JpaRepository + stats
├── service/
│   ├── FormationService.java       ← Logique métier formations
│   ├── EtudiantService.java        ← Logique métier étudiants
│   └── InscriptionService.java     ← Logique métier inscriptions
├── controller/
│   ├── FormationController.java    ← REST /api/formations
│   ├── EtudiantController.java     ← REST /api/etudiants
│   └── InscriptionController.java  ← REST /api/inscriptions
├── dto/
│   └── DTOs.java                   ← Request/Response DTOs
└── exception/
    └── GlobalExceptionHandler.java ← Gestion centralisée des erreurs
```

---

## 🌐 Endpoints REST

### Formations – `/api/formations`

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/api/formations` | Lister toutes les formations |
| GET | `/api/formations?search=lean` | Rechercher par mot-clé |
| GET | `/api/formations?categorie=Informatique` | Filtrer par catégorie |
| GET | `/api/formations/actives` | Formations actives uniquement |
| GET | `/api/formations/{id}` | Détail d'une formation |
| GET | `/api/formations/{id}/places` | Places restantes |
| POST | `/api/formations` | Créer une formation |
| PUT | `/api/formations/{id}` | Modifier une formation |
| DELETE | `/api/formations/{id}` | Désactiver une formation |

### Étudiants – `/api/etudiants`

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/api/etudiants` | Lister tous les étudiants |
| GET | `/api/etudiants/{id}` | Détail d'un étudiant |
| GET | `/api/etudiants/{id}/inscriptions` | Inscriptions d'un étudiant |
| POST | `/api/etudiants` | Créer un étudiant |
| PUT | `/api/etudiants/{id}` | Modifier un étudiant |
| DELETE | `/api/etudiants/{id}` | Supprimer un étudiant |

### Inscriptions – `/api/inscriptions`

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/api/inscriptions` | Lister toutes les inscriptions |
| GET | `/api/inscriptions/stats` | Statistiques (total, en attente…) |
| GET | `/api/inscriptions/{id}` | Détail d'une inscription |
| GET | `/api/inscriptions/dossier/{num}` | Suivi par numéro de dossier |
| POST | `/api/inscriptions` | Créer une inscription |
| PATCH | `/api/inscriptions/{id}/valider` | Valider une inscription |
| PATCH | `/api/inscriptions/{id}/refuser` | Refuser une inscription |
| DELETE | `/api/inscriptions/{id}` | Supprimer une inscription |

---

## 🚀 Lancement

### Prérequis
- Java 17+
- Maven 3.8+

### Commandes

```bash
# Cloner / extraire le projet
cd ensam-spring

# Compiler et lancer
mvn spring-boot:run

# Le serveur démarre sur http://localhost:8080
```

### Interfaces disponibles après démarrage
- **API REST** : http://localhost:8080/api/formations
- **Console H2** : http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:ensam_db`)
- **Frontend** : ouvrir `frontend/index.html` dans le navigateur

---

## 📋 Exemples de requêtes (curl / Postman)

```bash
# Lister les formations
curl http://localhost:8080/api/formations

# Créer un étudiant
curl -X POST http://localhost:8080/api/etudiants \
  -H "Content-Type: application/json" \
  -d '{"prenom":"Ali","nom":"Hassan","email":"ali@email.com","cin":"XY999","niveauEtudes":"Bac+3"}'

# S'inscrire à une formation
curl -X POST http://localhost:8080/api/inscriptions \
  -H "Content-Type: application/json" \
  -d '{"etudiantId":1,"formationId":2,"motivation":"Je souhaite me spécialiser en IA."}'

# Valider une inscription
curl -X PATCH http://localhost:8080/api/inscriptions/1/valider

# Suivre un dossier
curl http://localhost:8080/api/inscriptions/dossier/ENS-10234

# Statistiques
curl http://localhost:8080/api/inscriptions/stats
```

---

## 🗄️ Modèle de données

```
Etudiant (1) ──────< Inscription >────── (N) Formation
   id                    id                    id
   prenom           numeroDossier              titre
   nom              motivation                 categorie
   email            statut                     duree
   cin              dateInscription            placesDisponibles
   telephone                                   session
   niveauEtudes                                mode
```

---

## ✨ Fonctionnalités implémentées

- ✅ CRUD complet sur Formation, Étudiant, Inscription
- ✅ Relations JPA @ManyToOne / @OneToMany
- ✅ Validation des champs avec Bean Validation
- ✅ Gestion centralisée des erreurs (GlobalExceptionHandler)
- ✅ Requêtes JPQL personnalisées (recherche, stats, places restantes)
- ✅ Génération automatique du numéro de dossier (@PrePersist)
- ✅ Soft delete pour les formations
- ✅ Données de démo injectées au démarrage
- ✅ Frontend HTML qui consomme l'API REST (fetch/JSON)
- ✅ CORS activé (@CrossOrigin)

---

*ENSAM Meknès · Présentation Mini-Projet · Salle 9 · 28 Avril 2025 · 09h00*
