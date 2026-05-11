import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs/operators';
import { environment } from '../../environments/environment';
import { CacheService } from './cache.service';

export interface Course {
  id: number;
  courseId?: number;
  title: string;
  description: string;
  teacherId: number;
  startDate: string;
  endDate: string;
  category: string;
  status: string;
  maxStudents: number;
  creditHours: number;
  createdAt?: string;
  updatedAt?: string;
}

export interface Enrollment {
  id: number;
  enrollmentId: number;
  studentId: number;
  courseId: number;
  enrolledDate: string;
  completedDate: string;
  remarks: string;
  status: string;
}

@Injectable({ providedIn: 'root' })
export class CourseService {
  private apiUrl = `${environment.apiUrl}/api/courses`;

  constructor(private http: HttpClient, private cache: CacheService) {}

  getAll() {
    return this.cache.get<Course[]>(this.apiUrl);
  }

  getById(id: number) {
    return this.cache.get<Course>(`${this.apiUrl}/${id}`);
  }

  create(course: any) {
    return this.http.post<Course>(this.apiUrl, course).pipe(
      tap(() => this.cache.invalidate('/api/courses'))
    );
  }

  update(id: number, course: any) {
    return this.http.put<Course>(`${this.apiUrl}/${id}`, course).pipe(
      tap(() => this.cache.invalidate('/api/courses'))
    );
  }

  enroll(studentId: number, courseId: number) {
    return this.http.post<Enrollment>(`${this.apiUrl}/enroll`, { studentId, courseId }).pipe(
      tap(() => this.cache.invalidate('/api/courses/enroll'))
    );
  }

  getEnrollments() {
    return this.cache.get<Enrollment[]>(`${this.apiUrl}/enrollments`);
  }

  getEnrollmentsByStudent(studentId: number) {
    return this.cache.get<Enrollment[]>(`${this.apiUrl}/enrollments/student/${studentId}`);
  }
}
