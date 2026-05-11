import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CourseService, Enrollment } from '../../core/course.service';

@Component({
  selector: 'app-enrollments',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './enrollments.html',
  styleUrl: './enrollments.css'
})
export class EnrollmentsComponent implements OnInit {
  enrollments: Enrollment[] = [];
  filtered: Enrollment[] = [];
  loading = true;
  error = '';
  search = '';
  showModal = false;
  saving = false;
  modalError = '';

  form = { studentId: null as number | null, courseId: null as number | null };

  constructor(private courseService: CourseService) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.courseService.getEnrollments().subscribe({
      next: data => { this.enrollments = data; this.filtered = data; this.loading = false; },
      error: () => { this.error = 'Failed to load enrollments.'; this.loading = false; }
    });
  }

  onSearch() {
    const q = this.search.toLowerCase();
    this.filtered = this.enrollments.filter(e =>
      String(e.studentId).includes(q) || String(e.courseId).includes(q) || (e.status || '').toLowerCase().includes(q)
    );
  }

  openModal() {
    this.form = { studentId: null, courseId: null };
    this.modalError = '';
    this.showModal = true;
  }

  closeModal() { this.showModal = false; }

  save() {
    if (!this.form.studentId || !this.form.courseId) { this.modalError = 'Student ID and Course ID are required.'; return; }
    this.saving = true;
    this.modalError = '';
    this.courseService.enroll(this.form.studentId, this.form.courseId).subscribe({
      next: () => { this.saving = false; this.showModal = false; this.load(); },
      error: err => { this.modalError = err.error?.message || 'Failed to enroll.'; this.saving = false; }
    });
  }

  getStatusClass(status: string): string {
    const map: any = { ENROLLED: 'badge-success', COMPLETED: 'badge-info', DROPPED: 'badge-danger', SUSPENDED: 'badge-warning' };
    return map[status] || 'badge-default';
  }
}
