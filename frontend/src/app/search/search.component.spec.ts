import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';

import { SearchComponent } from './search.component';

describe('SearchComponent', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SearchComponent],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('shows an error when searching with a blank name', () => {
    const fixture = TestBed.createComponent(SearchComponent);
    const component = fixture.componentInstance;

    component.shortName = '   ';
    component.search();

    expect(component.errorMessage).toBe('Enter a short name to search.');
  });

  it('shows the full name when the lookup succeeds', () => {
    const fixture = TestBed.createComponent(SearchComponent);
    const component = fixture.componentInstance;

    component.shortName = 'Kishaun';
    component.search();

    const req = httpMock.expectOne('http://localhost:8080/api/names/Kishaun');
    req.flush({ shortName: 'Kishaun', fullName: 'Kishaunjith Senthiljith' });

    expect(component.fullName).toBe('Kishaunjith Senthiljith');
    expect(component.errorMessage).toBeNull();
  });

  it('shows a not-found message on a 404 response', () => {
    const fixture = TestBed.createComponent(SearchComponent);
    const component = fixture.componentInstance;

    component.shortName = 'Unknown';
    component.search();

    const req = httpMock.expectOne('http://localhost:8080/api/names/Unknown');
    req.flush('not found', { status: 404, statusText: 'Not Found' });

    expect(component.errorMessage).toBe('No full name found for "Unknown".');
    expect(component.fullName).toBeNull();
  });
});
