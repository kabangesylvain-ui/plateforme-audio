import { Component, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { KeycloakService } from 'keycloak-angular';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive, CommonModule],
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss'
})
export class NavbarComponent implements OnInit {
  username: string = '';

  constructor(private keycloak: KeycloakService) {}

  async ngOnInit() {
    // Récupérer le nom d'utilisateur depuis Keycloak
    if (this.keycloak.isLoggedIn()) {
      const userProfile = await this.keycloak.loadUserProfile();
      this.username = userProfile.username || 'Utilisateur';
    }
  }

  logout() {
    this.keycloak.logout(window.location.origin);
  }
}