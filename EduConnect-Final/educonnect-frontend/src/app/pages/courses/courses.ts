import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CourseService, Course } from '../../core/course.service';

@Component({
  selector: 'app-courses',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './courses.html',
  styleUrl: './courses.css'
})
export class CoursesComponent implements OnInit {
  courses: Course[] = [];
  filtered: Course[] = [];
  loading = true;
  error = '';
  search = '';
  showModal = false;
  saving = false;
  modalError = '';

  form = {
    title: '', description: '', teacherId: null as number | null,
    startDate: '', endDate: '', category: '', maxStudents: null as number | null, creditHours: null as number | null
  };

  constructor(private courseService: CourseService) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.courseService.getAll().subscribe({
      next: data => { this.courses = data; this.filtered = data; this.loading = false; },
      error: () => { this.error = 'Failed to load courses.'; this.loading = false; }
    });
  }

  onSearch() {
    const q = this.search.toLowerCase();
    this.filtered = this.courses.filter(c =>
      c.title.toLowerCase().includes(q) || (c.category || '').toLowerCase().includes(q)
    );
  }

  openModal() {
    this.form = { title: '', description: '', teacherId: null, startDate: '', endDate: '', category: '', maxStudents: null, creditHours: null };
    this.modalError = '';
    this.showModal = true;
  }

  closeModal() { this.showModal = false; }

  save() {
    if (!this.form.title || !this.form.teacherId) { this.modalError = 'Title and Teacher ID are required.'; return; }
    this.saving = true;
    this.modalError = '';
    this.courseService.create(this.form).subscribe({
      next: () => { this.saving = false; this.showModal = false; this.load(); },
      error: err => { this.modalError = err.error?.message || 'Failed to save.'; this.saving = false; }
    });
  }

  getStatusClass(status: string): string {
    const map: any = { ACTIVE: 'badge-success', ARCHIVED: 'badge-danger', DRAFT: 'badge-warning', PUBLISHED: 'badge-info' };
    return map[status] || 'badge-default';
  }
}
