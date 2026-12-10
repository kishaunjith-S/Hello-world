import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { NameMappingRequest, NameMappingResponse } from './name-mapping';

@Injectable({ providedIn: 'root' })
export class NameApiService {
  private readonly baseUrl = 'http://localhost:8080/api/names';

  constructor(private readonly http: HttpClient) {}

  search(shortName: string): Observable<NameMappingResponse> {
    return this.http.get<NameMappingResponse>(`${this.baseUrl}/${encodeURIComponent(shortName)}`);
  }

  add(request: NameMappingRequest): Observable<NameMappingResponse> {
    return this.http.post<NameMappingResponse>(this.baseUrl, request);
  }

  list(): Observable<NameMappingResponse[]> {
    return this.http.get<NameMappingResponse[]>(this.baseUrl);
  }

  delete(shortName: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${encodeURIComponent(shortName)}`);
  }
}
