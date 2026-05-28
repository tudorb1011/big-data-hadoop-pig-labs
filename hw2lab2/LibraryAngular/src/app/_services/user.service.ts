import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

const API_URL = 'http://localhost:8080/api/books/';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  constructor(private http: HttpClient) { }

  getAllBooks(): Observable<any> {
    return this.http.get(API_URL + 'all');
  }

  borrowBook(id: string): Observable<any> {
    return this.http.put(API_URL + 'borrow/' + id, {});
  }

  returnBook(id: string): Observable<any> {
    return this.http.put(API_URL + 'return/' + id, {});
  }

  addBook(title: string, author: string): Observable<any> {
    return this.http.post(API_URL + 'add', { title, author });
  }

  deleteBook(id: string): Observable<any> {
    return this.http.delete(API_URL + 'delete/' + id);
  }
}