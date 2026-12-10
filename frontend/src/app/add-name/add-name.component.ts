import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';

import { NameApiService } from '../name-api.service';

@Component({
  selector: 'app-add-name',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-name.component.html',
  styleUrl: './add-name.component.css'
})
export class AddNameComponent {
  @Output() added = new EventEmitter<void>();

  shortName = '';
  fullName = '';
  successMessage: string | null = null;
  errorMessage: string | null = null;
  loading = false;

  constructor(private readonly nameApiService: NameApiService) {}

  addName(): void {
    const shortName = this.shortName.trim();
    const fullName = this.fullName.trim();

    this.successMessage = null;
    this.errorMessage = null;

    if (!shortName || !fullName) {
      this.errorMessage = 'Both short name and full name are required.';
      return;
    }

    this.loading = true;

    this.nameApiService.add({ shortName, fullName }).subscribe({
      next: (response) => {
        this.successMessage = `Added "${response.shortName}" → "${response.fullName}".`;
        this.shortName = '';
        this.fullName = '';
        this.loading = false;
        this.added.emit();
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage =
          error.status === 409
            ? `A mapping for "${shortName}" already exists.`
            : 'Something went wrong while adding. Please try again.';
        this.loading = false;
      }
    });
  }
}
