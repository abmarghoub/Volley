# LAB 8 : Consommer un Web Service PHP 8 depuis une application Android avec Volley

---

### Réalisé par

**Abla MARGHOUB**

### Encadré par

**Pr. Mohamed LACHGAR**

### Module

**Techniques de Programmation Avancée**

### Établissement

**École Normale Supérieure - Université Cadi Ayyad**

---


## 1. Objectif du TP

- Comprendre le fonctionnement d’une application client-serveur avec Android et PHP.
- Apprendre à créer et consommer des Web Services REST pour manipuler une base de données.
- Développer des compétences en CRUD (Create, Read, Update, Delete) sur une base de données MySQL.
- Maîtriser l’utilisation de Volley pour les requêtes HTTP et Gson pour la gestion du JSON.
- Savoir mettre à jour dynamiquement l’interface utilisateur après modification des données.
- Gérer les alertes et confirmations pour sécuriser les actions critiques (modification, suppression).

---

## 2. Architecture du TP

### 2.1 Stack technologique

| Technologie            | Rôle dans le projet                        |
| ---------------------- | ------------------------------------------ |
| **Android Studio**     | IDE pour le développement Android          |
| **Java**               | Langage de programmation Android           |
| **Volley**             | Gestion des requêtes HTTP                  |
| **Gson**               | Conversion JSON ↔ objets Java              |
| **PHP 8**              | Backend pour gérer les opérations CRUD     |
| **MySQL / PhpMyAdmin** | Base de données pour stocker les étudiants |
| **XAMPP**              | Serveur local pour exécuter PHP et MySQL   |

---

### 2.2 Structure du projet

<img width="597" height="950" alt="image" src="https://github.com/user-attachments/assets/43f5d668-47f4-499b-9f1c-b5875664d2b3" />

### 2.3 Base de données :

<img width="222" height="232" alt="image" src="https://github.com/user-attachments/assets/2cc5058a-322f-41ab-86ab-c80e683d7da6" />

## 3. Résultat attendu

### Fonctionnalités principales

1. **Liste des étudiants**

   * Affichage dynamique de tous les étudiants depuis la base.
   * Icônes pour modifier et supprimer chaque étudiant.
   * Bouton "Ajouter" pour créer un nouvel étudiant.

2. **Ajouter un étudiant**

   * Formulaire avec `Nom`, `Prénom`, `Ville` et `Sexe`.
   * Validation et enregistrement dans la base de données.
   * Rafraîchissement automatique de la liste.

3. **Modifier un étudiant**

   * Sélection depuis l’icône d’édition.
   * Modification enregistrée dans la base.
   * Liste actualisée après la modification.

4. **Supprimer un étudiant**

   * Popup de confirmation avant suppression.
   * Suppression immédiate de la base et de l’interface.

## 4. Démonstration:

https://github.com/user-attachments/assets/90f9ecb9-7fea-4c8b-af4d-63037ea9dc75


