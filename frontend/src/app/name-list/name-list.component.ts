import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';

import { NameApiService } from '../name-api.service';
import { NameMappingResponse } from '../name-mapping';

@Component({
  selector: 'app-name-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './name-list.component.html',
  styleUrl: './name-list.component.css'
})
export class NameListComponent implements OnInit {
  mappings: NameMappingResponse[] = [];
  loading = false;
  errorMessage: string | null = null;
  deletingShortName: string | null = null;

  constructor(private readonly nameApiService: NameApiService) {}

  ngOnInit(): void {
    this.refresh();
  }

  refresh(): void {
    this.loading = true;
    this.errorMessage = null;

    this.nameApiService.list().subscribe({
      next: (mappings) => {
        this.mappings = mappings;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'Failed to load names.';
        this.loading = false;
      }
    });
  }

  remove(shortName: string): void {
    this.deletingShortName = shortName;
    this.errorMessage = null;

    this.nameApiService.delete(shortName).subscribe({
      next: () => {
        this.mappings = this.mappings.filter((mapping) => mapping.shortName !== shortName);
        this.deletingShortName = null;
      },
      error: () => {
        this.errorMessage = `Failed to delete "${shortName}".`;
        this.deletingShortName = null;
      }
    });
  }
}
