# 🎧 Plateforme Audio - Livres Audio Multilingues

Une plateforme complète pour convertir des PDF en livres audio multilingues, avec choix de la voix, traduction automatique et lecteur audio intégré.

## 🚀 Fonctionnalités

- **Conversion PDF → Audio** : Extraction du texte et synthèse vocale.
- **Découpage en chapitres** : Les PDF longs sont divisés en plusieurs chapitres audio.
- **Choix de la voix** : Plusieurs voix disponibles (Français, Anglais, Espagnol, Allemand, Italien).
- **Traduction automatique** : Traduction du texte avant la synthèse vocale.
- **Authentification sécurisée** : Gestion des utilisateurs via Keycloak (OAuth2/JWT).
- **Interface Web (Angular)** : Upload, liste des livres et lecteur audio.
- **Application Mobile (Flutter)** : Version mobile de la plateforme.

## 🏗️ Architecture

Le projet est divisé en plusieurs microservices :

| Service | Technologie | Port | Description |
|---------|-------------|------|-------------|
| **Backend** | Spring Boot (Java) | 8082 | API REST, gestion des livres et utilisateurs |
| **Frontend Web** | Angular | 4200 | Interface utilisateur web |
| **Service IA** | Python (FastAPI) | 8000 | Extraction PDF, traduction et synthèse vocale |
| **Mobile** | Flutter | - | Application mobile |
| **Base de données** | PostgreSQL | 5432 | Stockage des données |
| **Authentification** | Keycloak | 8081 | Gestion des utilisateurs et des tokens |

## 📋 Prérequis

- **Java 17+** (pour Spring Boot)
- **Node.js 20+** et **npm** (pour Angular)
- **Python 3.10+** (pour le service IA)
- **Flutter SDK** (pour l'application mobile)
- **Docker** et **Docker Compose** (pour PostgreSQL et Keycloak)

## 🛠️ Installation

### 1. Cloner le projet

```bash
git clone https://github.com/kabangesylvain-ui/plateforme-audio.git
cd plateforme-audio

2. Lancer l'infrastructure (Docker)
bash
cd infrastructure
docker compose up -d
Cela lance PostgreSQL (port 5432) et Keycloak (port 8081).

3. Configurer Keycloak
Connectez-vous à http://localhost:8081 (admin / admin).

Créez un realm plateforme.

Créez un client backend-api (confidentiel, avec secret).

Créez un client frontend-web (public, pour Angular et Flutter).

Ajoutez les URLs de redirection :

http://localhost:4200/* (Angular)

http://localhost:* (Flutter)

4. Lancer le Backend (Spring Boot)
bash
cd backend
./gradlew bootRun
L'API sera accessible sur http://localhost:8082.

5. Lancer le Service IA (Python)
bash
cd ai-service
python -m venv venv
source venv/Scripts/activate  # Windows
pip install -r requirements.txt
uvicorn main:app --reload --port 8000
Le service sera accessible sur http://localhost:8000.

6. Lancer le Frontend (Angular)
bash
cd frontend-web/frontend
npm install
npm start
L'application sera accessible sur http://localhost:4200.

7. Lancer l'Application Mobile (Flutter)
bash
cd mobile/plateforme_mobile
flutter pub get
flutter run -d chrome  # Pour le Web
# ou flutter run  # Pour Android/iOS
📖 Utilisation
Connectez-vous via Keycloak (utilisateur martin / martin123).

Uploadez un PDF depuis la page d'accueil.

Choisissez la voix et la langue de traduction.

Cliquez sur "Convertir en Audio".

Écoutez vos livres dans la section "Mes Livres".

🧪 Technologies utilisées
Backend : Spring Boot 4.2, Spring Security, JPA/Hibernate, PostgreSQL

Frontend : Angular 20, Bootstrap, Keycloak Angular

Service IA : FastAPI, PyMuPDF, Edge-TTS, Deep-Translator

Mobile : Flutter, Flutter AppAuth, Just Audio

Infrastructure : Docker, Keycloak

📄 Licence
Ce projet est sous licence MIT.

👤 Auteur
Kabange Sylvain - GitHub

text

---
