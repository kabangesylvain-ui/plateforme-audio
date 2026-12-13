import { KeycloakConfig } from 'keycloak-js';

const keycloakConfig: KeycloakConfig = {
  url: 'http://localhost:8081',
  realm: 'plateforme',
  clientId: 'frontend-web' // <-- Changé de backend-api à frontend-web
};

export default keycloakConfig;