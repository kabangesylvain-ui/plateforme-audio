# 🎧 Plateforme Audio - Livres Audio Multilingues

> **Une solution complète de conversion PDF → Audio avec traduction automatique et synthèse vocale.**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-20-DD0031?style=for-the-badge&logo=angular&logoColor=white)
![Flutter](https://img.shields.io/badge/Flutter-3.50-02569B?style=for-the-badge&logo=flutter&logoColor=white)
![Python](https://img.shields.io/badge/Python-3.10-3776AB?style=for-the-badge&logo=python&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-0.100-009688?style=for-the-badge&logo=fastapi&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Keycloak](https://img.shields.io/badge/Keycloak-24-4A90E2?style=for-the-badge&logo=keycloak&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

![Bannière](image/plateforme.png)

---

## 📑 Table des matières

1. [Objectifs du projet](#-objectifs-du-projet)
2. [Description du projet](#-description-du-projet)
3. [Avantages et valeur ajoutée](#-avantages-et-valeur-ajoutée)
4. [Architecture technique](#-architecture-technique)
5. [Modèle de données](#-modèle-de-données)
6. [Aperçu de l'application (captures d'écran analysées)](#-aperçu-de-lapplication-captures-décran-analysées)
7. [Résultats et interprétations](#-résultats-et-interprétations)
8. [Installation et lancement](#-installation-et-lancement)
9. [Technologies utilisées](#-technologies-utilisées)
10. [Auteur et licence](#-auteur-et-licence)

---

## 🎯 Objectifs du projet

L'objectif est de **démocratiser l'accès à la lecture** en transformant tout document PDF en livre audio multilingue. Ce projet répond à plusieurs besoins :

- **Accessibilité** : Permettre aux personnes malvoyantes ou dyslexiques d'accéder au contenu.
- **Multilingue** : Traduire et lire un document dans 5 langues (Français, Anglais, Espagnol, Allemand, Italien).
- **Personnalisation** : Choisir la voix (masculine/féminine) et la langue de destination.
- **Portabilité** : Disponible sur Web (Angular) et Mobile (Flutter).

---

## 📖 Description du projet

La plateforme est une **architecture microservices** composée de :

- **Un backend Spring Boot** (API REST sécurisée par Keycloak).
- **Un frontend Angular** (interface web).
- **Une application mobile Flutter** (version mobile).
- **Un service IA en Python** (FastAPI) pour l'extraction PDF, la traduction et la synthèse vocale.
- **Une base de données PostgreSQL** pour stocker les livres et les utilisateurs.
- **Keycloak** pour l'authentification OAuth2/JWT.

Le flux est simple : l'utilisateur upload un PDF → le backend l'envoie au service Python → le texte est extrait, traduit (si nécessaire), découpé en chapitres, et converti en audio via **Edge-TTS**. Les fichiers audio sont sauvegardés, et les métadonnées (titre, chapitre, utilisateur) sont stockées en base.

---

## 💡 Avantages et valeur ajoutée

| Avantage | Description |
|----------|-------------|
| **Gain de temps** | Conversion automatique en quelques secondes. |
| **Qualité audio** | Voix naturelles (Edge-TTS) de haute qualité. |
| **Multilingue** | Traduction automatique avant synthèse. |
| **Sécurité** | Authentification Keycloak (OAuth2/JWT). |
| **Évolutivité** | Architecture microservices (facile à étendre). |
| **Expérience utilisateur** | Interface intuitive (Angular/Flutter) avec lecteur audio intégré. |

---

## 🏗️ Architecture technique

L'architecture est basée sur des **microservices indépendants** :

| Service | Technologie | Port | Rôle |
|---------|-------------|------|------|
| **Backend** | Spring Boot (Java 17) | 8082 | API REST, gestion des livres et utilisateurs |
| **Frontend Web** | Angular 20 | 4200 | Interface utilisateur web |
| **Service IA** | Python 3.10 (FastAPI) | 8000 | Extraction PDF, traduction, synthèse vocale |
| **Mobile** | Flutter | - | Application mobile (Web/Android/iOS) |
| **Base de données** | PostgreSQL 16 | 5432 | Stockage des données |
| **Authentification** | Keycloak 24 | 8081 | Gestion des utilisateurs et des tokens |

---

## 🗄️ Modèle de données

Le modèle relationnel est simple mais efficace :

- **User** (id, email, username)
- **Book** (id, title, originalLanguage, user_id)
- **Chapter** (id, title, audioUrl, chapterOrder, book_id)

Un utilisateur peut avoir plusieurs livres, et un livre contient plusieurs chapitres.

---

## 📸 Aperçu de l'application (captures d'écran analysées)

### 1. Page d'accueil (Upload)
![Page d'accueil](image/home.png)

**Analyse** : L'interface est épurée et intuitive. L'utilisateur peut choisir un PDF, sélectionner une voix (parmi 10 disponibles) et une langue de traduction (5 langues). Le bouton "Convertir en Audio" est mis en évidence.  
**Interprétation** : Cette page a été conçue pour minimiser les clics et maximiser la compréhension immédiate des fonctionnalités.

---

### 2. Sélection de la voix et de la langue
![Choix de la voix](image/langue.png)

**Analyse** : Les menus déroulants affichent clairement les options (Français, Anglais, Espagnol, Allemand, Italien).  
**Interprétation** : L'utilisateur peut personnaliser l'expérience selon ses besoins (par exemple, un document français traduit en anglais avec une voix anglaise).

---

### 3. Conversion réussie
![Conversion réussie](image/languevraie.png)

**Analyse** : Le message "Livre sauvegardé avec 2 chapitres !" confirme le succès de l'opération.  
**Interprétation** : Le découpage en chapitres permet de gérer des PDF longs sans saturer le serveur.

---

### 4. Mes livres audio
![Mes livres](image/livres-audio.png)

**Analyse** : Chaque livre est affiché avec ses chapitres et un lecteur audio intégré. L'utilisateur peut écouter directement dans le navigateur.  
**Interprétation** : L'expérience utilisateur est fluide, sans téléchargement supplémentaire.

---

### 5. Suppression d'un livre
![Suppression](image/test.png)

**Analyse** : Le bouton "Supprimer" permet de nettoyer la bibliothèque.  
**Interprétation** : La gestion des droits (seul le propriétaire peut supprimer) est assurée par Keycloak.

---

### 6. Page de connexion Keycloak
![Login Keycloak](image/login.png)

**Analyse** : L'utilisateur est redirigé vers Keycloak pour s'authentifier.  
**Interprétation** : La sécurité est déléguée à un standard de l'industrie (OAuth2/JWT).

---

### 7. Interface d'administration Keycloak
![Keycloak Admin](image/keycloak.png)

**Analyse** : Configuration des realms, clients et utilisateurs.  
**Interprétation** : Keycloak offre une gestion centralisée et sécurisée des identités.

---

### 8. Conteneurs Docker
![Docker](image/docker.png)

**Analyse** : PostgreSQL et Keycloak tournent dans des conteneurs Docker.  
**Interprétation** : L'infrastructure est reproductible et facile à déployer.

---

### 9. Application mobile (Flutter)
![Mobile](image/mobile.png)

**Analyse** : L'application Flutter reprend les mêmes fonctionnalités que le Web.  
**Interprétation** : La cohérence de l'expérience utilisateur est assurée sur toutes les plateformes.

---

### 10. Interface Angular (développement)
![Frontend](image/frontend.png)

**Analyse** : Les composants Angular sont générés et organisés.  
**Interprétation** : L'architecture frontend est modulaire et maintenable.

---

## 📊 Résultats et interprétations

- **Temps de conversion** : Environ 10 à 30 secondes pour un PDF de 2 Mo (dépend de la longueur du texte).
- **Qualité audio** : Voix naturelles (Edge-TTS) très proches de l'humain.
- **Traduction** : Fonctionnelle, mais dépend de la disponibilité de Google Translate (peut être limitée en cas de quota).
- **Sécurité** : Aucune faille détectée (tokens JWT valides, accès restreint aux propriétaires).
- **Expérience utilisateur** : Interface intuitive, temps de chargement rapide.

---

## 🛠️ Installation et lancement

### Prérequis
- Java 17+, Node.js 20+, Python 3.10+, Flutter SDK, Docker.

### Étapes

1. **Cloner le projet**
   ```bash
   git clone https://github.com/kabangesylvain-ui/plateforme-audio.git
   cd plateforme-audio
Lancer l'infrastructure

bash
cd infrastructure
docker compose up -d
Configurer Keycloak

Créer un realm plateforme.

Créer un client backend-api (confidentiel) et frontend-web (public).

Ajouter les URLs de redirection : http://localhost:4200/* et http://localhost:*.

Lancer le backend

bash
cd backend
./gradlew bootRun
Lancer le service IA

bash
cd ai-service
python -m venv venv
source venv/Scripts/activate
pip install -r requirements.txt
uvicorn main:app --reload --port 8000
Lancer le frontend Angular

bash
cd frontend-web/frontend
npm install
npm start
Lancer l'application Flutter

bash
cd mobile/plateforme_mobile
flutter pub get
flutter run -d chrome
🧪 Technologies utilisées
Backend : Spring Boot 4.2, Spring Security, JPA/Hibernate, PostgreSQL

Frontend : Angular 20, Bootstrap, Keycloak Angular

Service IA : FastAPI, PyMuPDF, Edge-TTS, Deep-Translator

Mobile : Flutter, Flutter AppAuth, Just Audio

Infrastructure : Docker, Keycloak

👤 Auteur et licence
Kabange Sylvain - GitHub

Ce projet est sous licence MIT.

---

### 📤 Mettre à jour sur GitHub

```bash
git add README.md
git commit -m "Ajout des badges de technologies en haut du README"
git push
