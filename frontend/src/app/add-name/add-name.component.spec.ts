import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';

import { AddNameComponent } from './add-name.component';

describe('AddNameComponent', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddNameComponent],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('shows an error when fields are blank', () => {
    const fixture = TestBed.createComponent(AddNameComponent);
    const component = fixture.componentInstance;

    component.shortName = '';
    component.fullName = '';
    component.addName();

    expect(component.errorMessage).toBe('Both short name and full name are required.');
  });

  it('shows a success message after adding a new mapping', () => {
    const fixture = TestBed.createComponent(AddNameComponent);
    const component = fixture.componentInstance;

    component.shortName = 'Navei';
    component.fullName = 'Naveijith Indrajith';
    component.addName();

    const req = httpMock.expectOne('http://localhost:8080/api/names');
    expect(req.request.method).toBe('POST');
    req.flush({ shortName: 'Navei', fullName: 'Naveijith Indrajith' });

    expect(component.successMessage).toBe('Added "Navei" → "Naveijith Indrajith".');
    expect(component.shortName).toBe('');
    expect(component.fullName).toBe('');
  });

  it('emits "added" after a successful add', () => {
    const fixture = TestBed.createComponent(AddNameComponent);
    const component = fixture.componentInstance;
    const addedSpy = jasmine.createSpy('added');
    component.added.subscribe(addedSpy);

    component.shortName = 'Navei';
    component.fullName = 'Naveijith Indrajith';
    component.addName();

    const req = httpMock.expectOne('http://localhost:8080/api/names');
    req.flush({ shortName: 'Navei', fullName: 'Naveijith Indrajith' });

    expect(addedSpy).toHaveBeenCalled();
  });

  it('shows a conflict message on a 409 response', () => {
    const fixture = TestBed.createComponent(AddNameComponent);
    const component = fixture.componentInstance;

    component.shortName = 'Kishaun';
    component.fullName = 'Someone Else';
    component.addName();

    const req = httpMock.expectOne('http://localhost:8080/api/names');
    req.flush('conflict', { status: 409, statusText: 'Conflict' });

    expect(component.errorMessage).toBe('A mapping for "Kishaun" already exists.');
  });
});
