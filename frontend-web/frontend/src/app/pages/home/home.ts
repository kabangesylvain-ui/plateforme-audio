import { Component } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './home.html',
  styleUrl: './home.scss'
})
export class HomeComponent {
  selectedFile: File | null = null;
  isUploading = false;
  message = '';
  selectedVoice = 'fr-FR-DeniseNeural';
  targetLanguage = 'fr'; // <-- Langue de traduction

  constructor(
    private http: HttpClient,
    private keycloak: KeycloakService
  ) {}

  onFileSelected(event: any) {
    this.selectedFile = event.target.files[0];
  }

  async uploadFile() {
    if (!this.selectedFile) return;

    this.isUploading = true;
    this.message = '';

    try {
      const token = await this.keycloak.getToken();
      const headers = new HttpHeaders({ 'Authorization': `Bearer ${token}` });

      const formData = new FormData();
      formData.append('file', this.selectedFile);
      formData.append('voice', this.selectedVoice);
      formData.append('targetLanguage', this.targetLanguage); // <-- Ajout de la langue

      this.http.post('http://localhost:8082/api/books/upload', formData, { 
        headers: headers,
        responseType: 'text' 
      }).subscribe({
        next: (response) => {
          this.message = response;
          this.isUploading = false;
        },
        error: (err) => {
          console.error(err);
          this.message = "Erreur : " + (err.error?.message || err.message);
          this.isUploading = false;
        }
      });
    } catch (error) {
      this.message = "Erreur d'authentification";
      this.isUploading = false;
    }
  }
}