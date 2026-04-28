import { Component } from '@angular/core';
import { Book } from '../../model/book';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { BooksService } from '../../services/books.service';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { debounceTime, distinctUntilChanged, switchMap } from 'rxjs/operators';

@Component({
  selector: 'bs-book-list',
  templateUrl: './book-list.component.html',
  styleUrls: ['./book-list.component.scss'],
  standalone: true,
  imports: [RouterLink, ReactiveFormsModule]
})
export class BookListComponent {
  books: Book[];
  readonly searchControl = new FormControl('');

  constructor(
    private readonly activatedRoute: ActivatedRoute,
    private readonly booksService: BooksService
  ) {
    this.books = this.activatedRoute.snapshot.data['books'];

    this.searchControl.valueChanges.pipe(
      debounceTime(200),
      distinctUntilChanged(),
      switchMap(query => {
        if (!query || query.length < 2) {
          return this.booksService.getAllBooks();
        }
        return this.booksService.searchBooks(query);
      })
    ).subscribe(books => {
      this.books = books;
    });
  }
}
