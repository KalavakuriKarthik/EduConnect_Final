import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs/operators';
import { environment } from '../../environments/environment';
import { CacheService } from './cache.service';

export interface Student {
  id: number;
  studentId?: number;
  name: string;
  email: string;
  phone: string;
  dob: string;
  gender: string;
  address: string;
  status: string;
  userId?: number;
  createdAt?: string;
  updatedAt?: string;
}

@Injectable({ providedIn: 'root' })
export class StudentService {
  private apiUrl = `${environment.apiUrl}/api/students`;

  constructor(private http: HttpClient, private cache: CacheService) {}

  getAll() {
    return this.cache.get<Student[]>(this.apiUrl);
  }

  getById(id: number) {
    return this.cache.get<Student>(`${this.apiUrl}/${id}`);
  }

  getByUserId(userId: number) {
    return this.cache.get<Student>(`${this.apiUrl}/user/${userId}`);
  }

  create(student: any) {
    return this.http.post<Student>(this.apiUrl, student).pipe(
      tap(() => this.cache.invalidate('/api/students'))
    );
  }

  update(id: number, student: any) {
    return this.http.put<Student>(`${this.apiUrl}/${id}`, student).pipe(
      tap(() => this.cache.invalidate('/api/students'))
    );
  }

  delete(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}`).pipe(
      tap(() => this.cache.invalidate('/api/students'))
    );
  }
}
