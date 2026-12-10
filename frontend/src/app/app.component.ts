import { Component } from '@angular/core';

import { SearchComponent } from './search/search.component';
import { AddNameComponent } from './add-name/add-name.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [SearchComponent, AddNameComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Naming Repo';
}
