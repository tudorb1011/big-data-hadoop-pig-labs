import { Component, OnInit } from '@angular/core';
import { UserService } from '../_services/user.service';

@Component({
  selector: 'app-board-admin',
  templateUrl: './board-admin.component.html',
  styleUrls: ['./board-admin.component.css']
})
export class BoardAdminComponent implements OnInit {
  books: any[] = [];
  message = '';
  newTitle = '';
  newAuthor = '';

  constructor(private userService: UserService) { }

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks(): void {
    this.userService.getAllBooks().subscribe({
      next: data => { this.books = data; },
      error: err => { this.message = err.error.message; }
    });
  }

  addBook(): void {
    this.userService.addBook(this.newTitle, this.newAuthor).subscribe({
      next: () => {
        this.message = 'Book added!';
        this.newTitle = '';
        this.newAuthor = '';
        this.loadBooks();
      },
      error: err => { this.message = err.error.message; }
    });
  }

  deleteBook(id: string): void {
    this.userService.deleteBook(id).subscribe({
      next: () => { this.message = 'Book deleted!'; this.loadBooks(); },
      error: err => { this.message = err.error.message; }
    });
  }
}