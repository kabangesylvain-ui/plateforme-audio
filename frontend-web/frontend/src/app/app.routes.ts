import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home';
import { BooksComponent } from './pages/books/books';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'books', component: BooksComponent },
  { path: '**', redirectTo: '' }
];