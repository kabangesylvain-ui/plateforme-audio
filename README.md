<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:6a11cb,100:2575fc&height=200&section=header&text=Plateforme%20Audio&fontSize=54&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Convertir%20un%20PDF%20en%20livre%20audio%20multilingue&descSize=19&descAlignY=60" alt="Bannière Plateforme Audio" width="100%">

<img src="https://readme-typing-svg.herokuapp.com?font=Fira+Code&weight=600&size=20&pause=1200&color=2575FC&center=true&vCenter=true&width=800&lines=PDF+%E2%86%92+texte+%E2%86%92+traduction+%E2%86%92+voix+neuronale;Spring+Boot+%C2%B7+FastAPI+%C2%B7+Angular+%C2%B7+Flutter;Authentification+Keycloak+(OAuth2%2FJWT);Web+et+mobile+%C2%B7+5+langues" alt="Texte animé">

<br>

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2-6DB33F?logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-20-DD0031?logo=angular&logoColor=white)
![Flutter](https://img.shields.io/badge/Flutter-3.x-02569B?logo=flutter&logoColor=white)
![Python](https://img.shields.io/badge/Python-3.10-3776AB?logo=python&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-Python-009688?logo=fastapi&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-316192?logo=postgresql&logoColor=white)
![Keycloak](https://img.shields.io/badge/Keycloak-24-4A90E2?logo=keycloak&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow)

**Projet Master 2 · Architecture microservices · Web et mobile**

*Transformer n'importe quel document PDF en livre audio, dans la langue et avec la voix de son choix.*

<img src="image/languevraie.png" alt="Interface de conversion PDF vers livre audio" width="88%">

</div>

---

> **En 30 secondes.** Une plateforme **microservices** : l'utilisateur se connecte (Keycloak), dépose un **PDF**, choisit une **voix** et une **langue de traduction**, et reçoit un **livre audio découpé en chapitres**, écoutable dans le navigateur ou sur mobile. Six briques communiquent entre elles : **Spring Boot** (API sécurisée), **FastAPI** (extraction PDF, traduction, synthèse vocale), **Angular** (web), **Flutter** (mobile), **PostgreSQL** et **Keycloak**.

---

## 📑 Table des matières

| | Section | | Section |
|---|---------|---|---------|
| 1 | [Contexte et objectif](#-contexte-et-objectif) | 8 | [Contrôle de cohérence](#-contrôle-de-cohérence) |
| 2 | [Le problème central](#-le-problème-central) | 9 | [Analyse critique](#-analyse-critique) |
| 3 | [Description du projet](#-description-du-projet) | 10 | [Installation et lancement](#-installation-et-lancement) |
| 4 | [Architecture](#️-architecture) | 11 | [Structure du projet](#-structure-du-projet) |
| 5 | [Modèle de données](#️-modèle-de-données) | 12 | [Technologies](#-technologies) |
| 6 | [Démonstration commentée](#-démonstration-commentée) | 13 | [Compétences démontrées](#-compétences-démontrées) |
| 7 | [Ce que les captures démontrent](#-ce-que-les-captures-démontrent) | 14 | [Limites et perspectives](#-limites-et-perspectives) |

---

## 🎯 Contexte et objectif

Beaucoup de contenus utiles (cours, rapports, manuels) n'existent qu'en PDF, un format peu pratique pour les personnes **malvoyantes ou dyslexiques**, pour celles qui veulent **écouter en déplacement**, ou pour celles qui lisent **dans une autre langue** que celle du document.

**Objectif :** permettre à n'importe quel utilisateur de convertir un PDF en livre audio multilingue, depuis le web ou un téléphone, avec une authentification sérieuse et une architecture facile à faire évoluer.

| # | Objectif spécifique |
|---|---------------------|
| 1 | **Accessibilité** : rendre un document lisible à l'oreille |
| 2 | **Multilingue** : traduire puis lire le texte en français, anglais, espagnol, allemand ou italien |
| 3 | **Personnalisation** : choisir la voix et la langue de destination |
| 4 | **Portabilité** : une application web (Angular) et une application mobile (Flutter) |
| 5 | **Sécurité** : déléguer l'authentification à un standard (Keycloak, OAuth2/JWT) |
| 6 | **Reproductibilité** : une infrastructure lançable avec Docker Compose |

## 🧩 Le problème central

> **Comment automatiser, de bout en bout, la conversion d'un document en livre audio traduit, tout en gardant une architecture sécurisée, modulaire et utilisable sur plusieurs plateformes ?**

| Difficulté | Pourquoi c'est difficile | Réponse apportée |
|------------|--------------------------|------------------|
| **Plusieurs technologies** | Java, Python, TypeScript et Dart doivent coopérer | Microservices indépendants communiquant par API REST |
| **Documents longs** | Un PDF entier est trop volumineux pour une seule synthèse vocale | Découpage en chapitres, un fichier audio par chapitre |
| **Chaîne de traitement** | Extraction, traduction et voix sont trois métiers différents | Service Python dédié (PyMuPDF, Deep-Translator, Edge-TTS) |
| **Sécurité** | Gérer soi-même des mots de passe est risqué | Keycloak (OAuth2/JWT) : l'application ne voit jamais les mots de passe |
| **Deux clients** | Web et mobile doivent partager la même API | Un backend unique, deux clients (Angular et Flutter) |
| **Déploiement** | Plusieurs services à installer et configurer | Infrastructure (base de données, Keycloak) lancée avec Docker Compose |
| **Cohérence voix / langue** | Une voix anglaise qui lit du français est inintelligible | Point identifié et à corriger (voir l'analyse critique) |

## 📖 Description du projet

| Brique | Rôle | Technologie |
|--------|------|-------------|
| **Backend** | API REST sécurisée, gestion des livres et des utilisateurs | Spring Boot (Java 17), Spring Security, JPA |
| **Service IA** | Extraction du texte, traduction, synthèse vocale | FastAPI, PyMuPDF, Deep-Translator, Edge-TTS |
| **Frontend web** | Interface utilisateur | Angular 20, Bootstrap, Keycloak Angular |
| **Mobile** | Application Android / iOS / web | Flutter, Flutter AppAuth, Just Audio |
| **Base de données** | Livres, chapitres, utilisateurs | PostgreSQL 16 |
| **Authentification** | Comptes, jetons, rôles | Keycloak 24 |

Le flux tient en une phrase : **l'utilisateur dépose un PDF, le backend le confie au service Python, qui en extrait le texte, le traduit si besoin, le découpe en chapitres et le convertit en audio ; les fichiers sont sauvegardés et les métadonnées enregistrées en base.**

## 🏗️ Architecture

```mermaid
sequenceDiagram
    actor U as Utilisateur
    participant C as Client<br/>Angular / Flutter
    participant K as Keycloak
    participant B as Backend<br/>Spring Boot :8082
    participant A as Service IA<br/>FastAPI :8000
    participant D as PostgreSQL

    U->>C: Ouvre l'application
    C->>K: Redirection vers la connexion
    K-->>C: Jeton JWT
    U->>C: Dépose un PDF, choisit voix et langue
    C->>B: Envoi du PDF (jeton JWT)
    B->>A: PDF, voix, langue
    A->>A: Extraction du texte (PyMuPDF)
    A->>A: Traduction (Deep-Translator)
    A->>A: Découpage en chapitres
    A->>A: Synthèse vocale (Edge-TTS)
    A-->>B: Fichiers audio et chapitres
    B->>D: Enregistre le livre et les chapitres
    B-->>C: « Livre sauvegardé avec 2 chapitres ! »
```

| Service | Technologie | Port | Rôle |
|---------|-------------|:----:|------|
| **Backend** | Spring Boot | 8082 | API REST, gestion des livres et des utilisateurs |
| **Frontend web** | Angular 20 | 4200 | Interface utilisateur |
| **Service IA** | FastAPI (Python 3.10) | 8000 | Extraction PDF, traduction, synthèse vocale |
| **Keycloak** | Keycloak 24 | 8081 | Comptes et jetons |
| **Base de données** | PostgreSQL 16 | 5432 | Stockage des données |
| **Mobile** | Flutter | n/a | Client Android / iOS / web |

## 🗄️ Modèle de données

```mermaid
erDiagram
    USER ||--o{ BOOK : possede
    BOOK ||--o{ CHAPTER : contient
    USER {
        long id
        string email
        string username
    }
    BOOK {
        long id
        string title
        string originalLanguage
        long user_id
    }
    CHAPTER {
        long id
        string title
        string audioUrl
        int chapterOrder
        long book_id
    }
```

Un utilisateur possède plusieurs livres, et un livre contient plusieurs chapitres ordonnés (`chapterOrder`), chacun associé à un fichier audio (`audioUrl`).

## 📸 Démonstration commentée

Les captures suivent le parcours réel d'un utilisateur : **connexion → dépôt → options → résultat → bibliothèque → mobile**, puis les coulisses (**Keycloak, Docker, Angular**). Chacune est expliquée : ce qu'on **observe**, ce que ça **démontre**, et ce qu'il **reste à corriger**.

### Étape 1 · Connexion sécurisée (Keycloak)

<p align="center">
  <img src="image/login.png" alt="Page de connexion Keycloak" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Une page **« Connectez-vous à votre compte »** sur fond de polygones sombres, avec le titre **PLATEFORME**, les champs « Nom d'utilisateur ou adresse e-mail » et « Mot de passe » (avec bouton pour l'afficher) et un bouton bleu **« Se connecter »**. |
| 🧠 **Interprétation** | L'utilisateur est redirigé vers **Keycloak** : l'application ne voit jamais le mot de passe, elle reçoit uniquement un **jeton JWT** (OAuth2 / OpenID Connect). C'est le standard de l'industrie, et la page est déjà personnalisée aux couleurs du projet. |
| 🎓 **Compétence** | Délégation de l'authentification, OAuth2 / OIDC |

### Étape 2 · Page d'accueil : dépôt d'un PDF

<p align="center">
  <img src="image/plateforme.png" alt="Page d'accueil : conversion d'un PDF" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Une barre de navigation affiche **« Bonjour, Martin »** et trois boutons : **Télécharger**, **Mes livres** et **Déconnexion** (en rouge). Au centre, **« Convertir un PDF en Livre Audio »** avec un sélecteur de fichier (« Aucun fichier choisi ») et un bouton **« Convertir en audio »**, qui apparaît atténué. |
| 🧠 **Interprétation** | L'interface est volontairement **minimale** : un seul geste (choisir un fichier). Le prénom affiché vient de la session authentifiée. Le bouton atténué indique qu'aucune action n'est possible tant qu'aucun fichier n'est choisi. Cette capture correspond à une **première version** : les choix de voix et de langue n'y figurent pas encore (ils apparaissent à l'étape suivante). |
| 🎓 **Compétence** | Interface Angular épurée, état de l'utilisateur connecté |

### Étape 3 · Choix de la voix et de la langue

<table>
  <tr>
    <td width="50%" valign="top">
      <b>Voix anglaise, texte original</b><br><br>
      <img src="image/langue.png" alt="Voix Anglais (Guy), langue Français (original)" width="100%"><br><br>
      Fichier <code>Reseau.pdf</code>, voix <b>« Anglais (Guy) »</b>, langue de traduction <b>« Français (original) »</b>. Message : <i>« Livre sauvegardé avec 2 chapitres ! »</i>
    </td>
    <td width="50%" valign="top">
      <b>Voix française, traduction anglaise</b><br><br>
      <img src="image/languevraie.png" alt="Voix Français (Denise), langue Anglais" width="100%"><br><br>
      Même fichier, voix <b>« Français (Denise) »</b>, langue de traduction <b>« Anglais »</b>. Même message de succès, avec la barre de navigation (« Bonjour, Martin »).
    </td>
  </tr>
</table>

| | |
|---|---|
| 🧠 **Interprétation** | Les deux listes déroulantes rendent la **personnalisation** possible : la voix (par exemple « Denise » ou « Guy ») et la langue de destination parmi cinq. Le message de succès confirme que la conversion s'est terminée et que le document a été **découpé en 2 chapitres**, ce qui évite de traiter un PDF long en un seul bloc. |
| ⚠️ **À corriger** | **Dans les deux captures, la voix ne correspond pas à la langue du texte lu** : une voix anglaise lit un texte français (capture de gauche), et une voix française lit un texte traduit en anglais (capture de droite). Une voix lit mal une langue qui n'est pas la sienne. Les deux listes sont indépendantes, alors que la voix devrait **dépendre** de la langue choisie (voir l'analyse critique). |
| 🎓 **Compétence** | Pipeline de traduction et synthèse vocale, découpage en chapitres |

### Étape 4 · Bibliothèque : « Mes livres audio »

<p align="center">
  <img src="image/livres-audio.png" alt="Mes livres audio" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Le titre **« Mes Livres Audio »** avec trois cartes, toutes intitulées **« Réseau.pdf »**, avec la mention **« Langue : fr »** et un **lecteur audio intégré** de durée **0:52** chacune. |
| 🧠 **Interprétation** | L'utilisateur écoute directement **dans le navigateur**, sans rien télécharger. Les trois cartes identiques viennent de **trois conversions successives du même fichier** : le système ne détecte pas les doublons. « Langue : fr » correspond à la **langue d'origine** du document (champ `originalLanguage` du modèle de données), pas à celle de l'audio produit. Chaque carte n'affiche qu'**un seul lecteur**, alors que la conversion annonçait deux chapitres. |
| ⚠️ **À corriger** | Détecter les doublons, afficher **la langue et la voix de l'audio**, **lister les chapitres** d'un livre, retirer l'extension « .pdf » du titre. |
| 🎓 **Compétence** | Persistance par utilisateur, lecture audio dans le navigateur |

### Étape 5 · Application mobile (Flutter)

<p align="center">
  <img src="image/mobile.png" alt="Application mobile Flutter" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Un écran d'accueil avec une icône de casque, le titre **« Plateforme Audio »** et un bouton **« Se connecter avec Keycloak »**. |
| 🧠 **Interprétation** | L'application mobile utilise **la même authentification** que le web (Flutter AppAuth, flux OAuth2) et donc le même backend. Cette capture montre **l'écran de connexion uniquement** : elle ne prouve pas à elle seule que toutes les fonctions du web sont disponibles sur mobile. |
| ⚠️ **À compléter** | Ajouter des captures du mobile après connexion (dépôt d'un PDF, bibliothèque, lecteur) pour démontrer l'équivalence avec le web. |
| 🎓 **Compétence** | Développement mobile multiplateforme, OAuth2 mobile |

### Étape 6 · Coulisses : Keycloak

<table>
  <tr>
    <td width="50%" valign="top">
      <b>Le realm « plateforme »</b><br><br>
      <img src="image/home.png" alt="Console Keycloak : Bienvenue sur plateforme" width="100%"><br><br>
      L'écran <i>« Bienvenue sur plateforme »</i> de la console d'administration, avec les menus <b>Clients, Client scopes, Realm roles, Users, Groups, Sessions, Events</b> et <b>Realm settings</b>.
    </td>
    <td width="50%" valign="top">
      <b>Liste des clients (realm master)</b><br><br>
      <img src="image/keycloak.png" alt="Liste des clients Keycloak" width="100%"><br><br>
      Sept clients OpenID Connect : <code>compte</code>, <code>console de compte</code>, <code>admin-cli</code>, <code>courtier</code>, <code>master-realm</code>, <code>plateforme-realm</code>, <code>console d'administration de sécurité</code>.
    </td>
  </tr>
</table>

| | |
|---|---|
| 🧠 **Interprétation** | Le projet utilise un **realm dédié** (`plateforme`), séparé du realm d'administration par défaut (`master`). Le client `plateforme-realm` est un client technique créé automatiquement par Keycloak pour gérer ce realm depuis le realm master. La console est en français et accessible sur `localhost:8081`. |
| ⚠️ **À compléter** | La capture de droite montre les clients **par défaut du realm master**, pas ceux de l'application (`backend-api` et `frontend-web`). Pour démontrer votre configuration, faites une capture de la liste des clients **du realm `plateforme`**. |
| 🎓 **Compétence** | Administration de Keycloak, realms, clients, utilisateurs |

### Étape 7 · Infrastructure Docker

<p align="center">
  <img src="image/docker.png" alt="Docker Desktop" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Docker Desktop affiche le projet **« infrastructure »** en cours d'exécution (pastille verte, CPU 0,42 %), avec une utilisation globale d'environ **0,3 % du CPU** et **977,5 Mo de mémoire sur 7,58 Go**. D'autres éléments sont arrêtés : un projet **« clinique »**, un conteneur `ubuntu` et un conteneur `hello-world`. |
| 🧠 **Interprétation** | L'infrastructure (PostgreSQL et Keycloak) tourne dans un **projet Docker Compose** qui consomme **moins de 1 Go de mémoire** : elle se lance sur un portable. Les éléments arrêtés ne font pas partie de ce projet (anciens tests et autre projet), ils apparaissent dans la capture parce qu'ils partagent la même machine. |
| ⚠️ **À corriger** | Nettoyer les conteneurs de test avant la capture, ou la recadrer sur le projet « infrastructure ». |
| 🎓 **Compétence** | Conteneurisation, Docker Compose |

### Étape 8 · Structure du frontend Angular

<p align="center">
  <img src="image/frontend.png" alt="Génération des composants Angular" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Un terminal dans `frontend-web/frontend` exécute `npx ng generate component` pour trois composants : **`components/navbar`**, **`pages/home`** et **`pages/books`**. Chacun reçoit quatre fichiers : `.ts`, `.html`, `.scss` et `.spec.ts`. |
| 🧠 **Interprétation** | L'interface est organisée en **composants réutilisables** : une barre de navigation partagée et deux pages (accueil et livres), correspondant aux écrans « Convertir » et « Mes livres ». Chaque composant vient avec son **fichier de test**. Les noms de fichiers sans suffixe `.component` correspondent aux conventions d'Angular 20. |
| ⚠️ **À remplacer** | Cette capture montre de la **génération de code**, pas de l'application : elle illustre surtout un début de projet. Une capture de l'arborescence `src/app/` ou des tests qui passent serait plus parlante. |
| 🎓 **Compétence** | Architecture Angular modulaire, composants, tests unitaires |

### Étape 9 · Suppression d'un livre

<p align="center">
  <img src="image/test.png" alt="Suppression d'un livre" width="85%">
</p>

| | |
|---|---|
| 👁️ **Observation** | Capture de la suppression d'un livre depuis la bibliothèque. |
| 🧠 **Interprétation** | La suppression est **réservée au propriétaire** du livre : le backend compare l'identité du jeton JWT au propriétaire enregistré en base. |
| ⚠️ **À vérifier** | Je n'ai pas pu examiner cette capture : relisez ce commentaire pour qu'il corresponde à ce qu'elle montre. Les cartes de « Mes livres audio » (étape 4) n'affichent pas de bouton « Supprimer » : précisez où il se trouve. |

## ✅ Ce que les captures démontrent

| Capacité | Illustrée par |
|----------|---------------|
| Authentification déléguée (OAuth2 / OIDC) | Étape 1 |
| Parcours utilisateur en un geste | Étape 2 |
| Personnalisation de la voix et de la langue | Étape 3 |
| Conversion bout en bout et découpage en chapitres | Étape 3 (« 2 chapitres ») |
| Bibliothèque personnelle avec lecteur intégré | Étape 4 |
| Client mobile partageant la même authentification | Étape 5 |
| Gestion d'un realm Keycloak dédié | Étape 6 |
| Infrastructure légère et reproductible | Étape 7 (< 1 Go de mémoire) |
| Frontend structuré en composants testables | Étape 8 |

## 🧪 Contrôle de cohérence

Ce tableau compare **ce que le projet annonce** avec **ce que les captures montrent**.

| Affirmation | Ce que montrent les captures | Verdict |
|-------------|------------------------------|:-------:|
| Page d'accueil avec choix de voix et de langue | `plateforme.png` n'affiche que le fichier et le bouton ; les menus apparaissent dans `langue.png` et `languevraie.png` | ⚠️ Versions différentes |
| « Livre sauvegardé avec 2 chapitres » | Les trois cartes de la bibliothèque affichent chacune un seul lecteur | ⚠️ Chapitres non listés |
| Voix adaptée à la langue de destination | Voix anglaise + texte français, puis voix française + texte anglais | ❌ Incohérence |
| Application mobile avec les mêmes fonctions | Seul l'écran de connexion est montré | ⚠️ Non démontré |
| Clients `backend-api` et `frontend-web` configurés | La liste montre les clients par défaut du realm master | ⚠️ Non démontré |
| Livres sans doublon | Trois livres identiques « Réseau.pdf » | ❌ Doublons possibles |
| Conteneurs PostgreSQL et Keycloak | Un projet Compose « infrastructure » en cours d'exécution | ✅ Cohérent |

## 🔬 Analyse critique

Un projet de ce type ne se juge pas seulement à ses réussites. Voici les points faibles observés, leur cause probable et le correctif prévu.

| Constat | Où | Cause probable | Correctif prévu |
|---------|-----|----------------|-----------------|
| **Voix qui ne correspond pas à la langue** | Étape 3 | Deux listes déroulantes indépendantes | Filtrer les voix selon la langue de destination, ou choisir automatiquement une voix par défaut |
| **Doublons dans la bibliothèque** | Étape 4 | Aucun contrôle à l'import | Calculer une empreinte (hash) du fichier, de la voix et de la langue ; proposer de réutiliser l'existant |
| **Langue de l'audio non enregistrée** | Étape 4 (`Langue : fr`) | Le modèle ne stocke que `originalLanguage` | Ajouter `targetLanguage` et `voice` au livre |
| **Chapitres non affichés** | Étape 4 | Une carte, un lecteur | Lister les chapitres de chaque livre avec leur propre lecteur |
| **Texte envoyé à des services externes** | Chaîne de traitement | Deep-Translator utilise Google Translate, Edge-TTS utilise un service en ligne de Microsoft | Le contenu du PDF **quitte la machine** : à ne pas utiliser sur des documents confidentiels. Alternative locale : un modèle de traduction (Argos, NLLB) et une voix locale (Piper, Coqui) |
| **Dépendance à des services non officiels** | Chaîne de traitement | Ces bibliothèques s'appuient sur des interfaces non garanties | Quotas et pannes possibles ; vérifier les conditions d'utilisation avant tout usage commercial |
| **Configuration Keycloak manuelle** | Installation | Realm et clients créés à la main | Exporter le realm en fichier JSON et l'importer automatiquement au démarrage du conteneur |
| **Aucun retour pendant la conversion** | Étape 3 | Appel synchrone | Barre de progression ou traitement asynchrone avec suivi d'état |
| **Pas de preuve de sécurité** | Documentation | Aucun audit ni test d'intrusion | Documenter les protections réelles (jetons, propriétaire du livre) sans affirmer l'absence de faille |
| **Conteneurs étrangers au projet** | Étape 7 | Environnement Docker partagé | Recadrer la capture ou nettoyer |

> Ces points sont **assumés et documentés** : savoir où s'arrêtent les limites d'un système fait partie de la rigueur attendue.

## 🚀 Installation et lancement

### Prérequis

- Java 17 ou supérieur
- Node.js 20 ou supérieur
- Python 3.10 ou supérieur
- Flutter SDK
- Docker et Docker Compose

<details open>
<summary><b>📦 Étapes d'installation</b></summary>

**1. Cloner le dépôt**

```bash
git clone https://github.com/kabangesylvain-ui/plateforme-audio.git
cd plateforme-audio
```

**2. Lancer l'infrastructure (PostgreSQL et Keycloak)**

```bash
cd infrastructure
docker compose up -d
```

**3. Configurer Keycloak** (console : http://localhost:8081)

| Élément | Valeur |
|---------|--------|
| Realm | `plateforme` |
| Client `backend-api` | Confidentiel |
| Client `frontend-web` | Public |
| URL de redirection | `http://localhost:4200/*` et `http://localhost:*` |
| Utilisateur de test | À créer dans le realm (par exemple « Martin ») |

**4. Lancer le backend (Spring Boot, port 8082)**

```bash
cd backend
./gradlew bootRun
```

**5. Lancer le service IA (FastAPI, port 8000)**

```bash
cd ai-service
python -m venv venv

# Windows (Git Bash)
source venv/Scripts/activate
# macOS / Linux
source venv/bin/activate

pip install -r requirements.txt
uvicorn main:app --reload --port 8000
```

**6. Lancer le frontend web (Angular, port 4200)**

```bash
cd frontend-web/frontend
npm install
npm start
```

**7. Lancer l'application mobile (Flutter)**

```bash
cd mobile/plateforme_mobile
flutter pub get
flutter run -d chrome
```

</details>

> La traduction et la synthèse vocale nécessitent **une connexion internet** (voir l'analyse critique).

## 📁 Structure du projet

<details>
<summary><b>Afficher l'arborescence</b></summary>

```
plateforme-audio/
├── backend/                       # API Spring Boot (livres, chapitres, utilisateurs)
├── ai-service/                    # Service FastAPI (PDF, traduction, synthèse vocale)
├── frontend-web/frontend/         # Application Angular
├── mobile/plateforme_mobile/      # Application Flutter
├── infrastructure/                # Docker Compose (PostgreSQL, Keycloak)
├── image/                         # Captures d'écran du README
├── .gitignore
└── README.md
```

</details>

## 🧰 Technologies

| Domaine | Outils |
|---------|--------|
| **Backend** | Spring Boot, Spring Security, JPA / Hibernate, PostgreSQL |
| **Service IA** | FastAPI, PyMuPDF, Deep-Translator, Edge-TTS |
| **Frontend web** | Angular 20, Bootstrap, Keycloak Angular |
| **Mobile** | Flutter, Flutter AppAuth, Just Audio |
| **Authentification** | Keycloak, OAuth2 / OpenID Connect, JWT |
| **Infrastructure** | Docker, Docker Compose |

## 🏆 Compétences démontrées

- **Architecture microservices** : plusieurs services dans trois langages qui communiquent par API REST
- **Sécurité moderne** : OAuth2 / OIDC avec Keycloak, jetons JWT, ressources réservées à leur propriétaire
- **Développement full stack et mobile** : Spring Boot, Angular, Flutter
- **Traitement de documents** : extraction de texte PDF, traduction, synthèse vocale
- **Conteneurisation** : infrastructure reproductible avec Docker Compose
- **Esprit critique** : incohérences identifiées, limites de confidentialité et dépendances externes documentées

## 🚧 Limites et perspectives

**Limites**

- Le contenu des PDF est envoyé à des **services en ligne** (traduction et voix) : ne convient pas à des documents confidentiels.
- Les bibliothèques de traduction et de voix reposent sur des **interfaces non officielles**, soumises à des quotas et à des changements.
- La **voix n'est pas liée à la langue** choisie, ce qui peut produire un audio peu naturel.
- Les temps de conversion ne sont **pas mesurés de façon systématique** : ils dépendent de la longueur du texte et de la connexion.
- Aucun **audit de sécurité** n'a été réalisé.

**Perspectives**

- Lier automatiquement la voix à la langue de destination
- Détecter les doublons et enregistrer la langue et la voix de chaque audio
- Afficher les chapitres et une barre de progression pendant la conversion
- Remplacer les services en ligne par des modèles **locaux** (traduction et voix)
- Importer automatiquement la configuration Keycloak (export du realm en JSON)
- Mesurer les temps de conversion sur un échantillon de PDF de tailles différentes
- Ajouter des tests automatisés et une chaîne d'intégration continue
- Déployer l'ensemble des services avec un seul `docker compose`

## 📄 Licence

Ce projet est distribué sous licence **MIT**.

---

<div align="center">

### 👤 Auteur

**Sylvain Kabange Mbuya** · Master 2 Big Data & Data Science Engineering

[![GitHub](https://img.shields.io/badge/GitHub-kabangesylvain--ui-181717?logo=github)](https://github.com/kabangesylvain-ui)

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:2575fc,100:6a11cb&height=100&section=footer" alt="" width="100%">

</div>
