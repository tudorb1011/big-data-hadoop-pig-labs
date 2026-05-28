import { Component, OnInit } from '@angular/core';
import { UserService } from '../_services/user.service';

@Component({
  selector: 'app-board-moderator',
  templateUrl: './board-moderator.component.html',
  styleUrls: ['./board-moderator.component.css']
})
export class BoardModeratorComponent implements OnInit {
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
        this.message = 'Book added successfully!';
        this.newTitle = '';
        this.newAuthor = '';
        this.loadBooks();
      },
      error: err => { this.message = err.error.message; }
    });
  }
}
