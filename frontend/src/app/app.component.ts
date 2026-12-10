import { Component } from '@angular/core';

import { SearchComponent } from './search/search.component';
import { AddNameComponent } from './add-name/add-name.component';
import { NameListComponent } from './name-list/name-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [SearchComponent, AddNameComponent, NameListComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Naming Repo';
}
