import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-books',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './books.html',
  styleUrl: './books.scss'
})
export class BooksComponent implements OnInit {
  books: any[] = [];

  constructor(
    private http: HttpClient,
    private keycloak: KeycloakService
  ) {}

  async ngOnInit() {
    await this.loadBooks();
  }

  async loadBooks() {
    try {
      const token = await this.keycloak.getToken();
      const headers = new HttpHeaders({ 'Authorization': `Bearer ${token}` });
      this.http.get<any[]>('http://localhost:8082/api/books', { headers })
        .subscribe(data => this.books = data);
    } catch (error) {
      console.error(error);
    }
  }

  async deleteBook(bookId: string) {
    if (!confirm('Voulez-vous vraiment supprimer ce livre ?')) return;
    
    try {
      const token = await this.keycloak.getToken();
      const headers = new HttpHeaders({ 'Authorization': `Bearer ${token}` });
      this.http.delete(`http://localhost:8082/api/books/${bookId}`, { headers, responseType: 'text' })
        .subscribe({
          next: () => {
            this.books = this.books.filter(b => b.id !== bookId);
          },
          error: (err) => alert("Erreur : " + err.message)
        });
    } catch (error) {
      console.error(error);
    }
  }
}