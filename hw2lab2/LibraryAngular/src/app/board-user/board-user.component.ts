import { Component, OnInit } from '@angular/core';
import { UserService } from '../_services/user.service';

@Component({
  selector: 'app-board-user',
  templateUrl: './board-user.component.html',
  styleUrls: ['./board-user.component.css']
})
export class BoardUserComponent implements OnInit {
  books: any[] = [];
  message = '';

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

  borrow(id: string): void {
    this.userService.borrowBook(id).subscribe({
      next: () => { this.message = 'Book borrowed successfully!'; this.loadBooks(); },
      error: err => { this.message = err.error.message; }
    });
  }

  return(id: string): void {
    this.userService.returnBook(id).subscribe({
      next: () => { this.message = 'Book returned successfully!'; this.loadBooks(); },
      error: err => { this.message = err.error.message; }
    });
  }
}
