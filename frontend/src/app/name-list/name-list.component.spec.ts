import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';

import { NameListComponent } from './name-list.component';

describe('NameListComponent', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NameListComponent],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('loads the mapping list on init', () => {
    const fixture = TestBed.createComponent(NameListComponent);
    fixture.detectChanges();

    const req = httpMock.expectOne('http://localhost:8080/api/names');
    expect(req.request.method).toBe('GET');
    req.flush([
      { shortName: 'Kishaun', fullName: 'Kishaunjith Senthiljith' },
      { shortName: 'Navei', fullName: 'Naveijith Indrajith' }
    ]);

    expect(fixture.componentInstance.mappings.length).toBe(2);
  });

  it('shows an error when loading fails', () => {
    const fixture = TestBed.createComponent(NameListComponent);
    fixture.detectChanges();

    const req = httpMock.expectOne('http://localhost:8080/api/names');
    req.flush('error', { status: 500, statusText: 'Server Error' });

    expect(fixture.componentInstance.errorMessage).toBe('Failed to load names.');
  });

  it('removes a mapping from the list after a successful delete', () => {
    const fixture = TestBed.createComponent(NameListComponent);
    const component = fixture.componentInstance;
    fixture.detectChanges();

    httpMock.expectOne('http://localhost:8080/api/names').flush([
      { shortName: 'Kishaun', fullName: 'Kishaunjith Senthiljith' }
    ]);

    component.remove('Kishaun');

    const deleteReq = httpMock.expectOne('http://localhost:8080/api/names/Kishaun');
    expect(deleteReq.request.method).toBe('DELETE');
    deleteReq.flush(null);

    expect(component.mappings.length).toBe(0);
  });
});
