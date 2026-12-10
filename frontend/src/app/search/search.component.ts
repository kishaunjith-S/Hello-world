import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';

import { NameApiService } from '../name-api.service';

@Component({
  selector: 'app-search',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './search.component.html',
  styleUrl: './search.component.css'
})
export class SearchComponent {
  shortName = '';
  fullName: string | null = null;
  errorMessage: string | null = null;
  loading = false;

  constructor(private readonly nameApiService: NameApiService) {}

  search(): void {
    const query = this.shortName.trim();
    if (!query) {
      this.fullName = null;
      this.errorMessage = 'Enter a short name to search.';
      return;
    }

    this.loading = true;
    this.fullName = null;
    this.errorMessage = null;

    this.nameApiService.search(query).subscribe({
      next: (response) => {
        this.fullName = response.fullName;
        this.loading = false;
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage =
          error.status === 404
            ? `No full name found for "${query}".`
            : 'Something went wrong while searching. Please try again.';
        this.loading = false;
      }
    });
  }
}
