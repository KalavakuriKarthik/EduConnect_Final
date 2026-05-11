import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StudentService, Student } from '../../core/student.service';
import { CourseService } from '../../core/course.service';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {
  studentCount = signal<number | string>(0);
  courseCount = signal<number>(0);
  enrollmentCount = signal<number | string>(0);
  loading = signal(true);
  studentProfile = signal<Student | null>(null);
  editing = signal(false);
  saving = signal(false);
  saveError = signal('');
  saveSuccess = signal('');

  editForm = { name: '', phone: '', address: '', status: 'ACTIVE' };

  constructor(
    private studentService: StudentService,
    private courseService: CourseService,
    public authService: AuthService
  ) {}

  ngOnInit() { this.loadData(); }

  refreshData() { this.loadData(); }

  toggleEdit() {
    this.editing.set(!this.editing());
    this.saveError.set('');
    this.saveSuccess.set('');
    if (this.editing()) {
      const p = this.studentProfile();
      this.editForm = {
        name: p?.name || '',
        phone: p?.phone || '',
        address: p?.address || '',
        status: p?.status || 'ACTIVE'
      };
    }
  }

  saveProfile() {
    if (!this.editForm.name) { this.saveError.set('Name is required.'); return; }
    this.saving.set(true);
    this.saveError.set('');
    const id = this.studentProfile()?.id;
    if (!id) return;

    this.studentService.update(id, this.editForm).subscribe({
      next: updated => {
        this.studentProfile.set(updated);
        this.saving.set(false);
        this.editing.set(false);
        this.saveSuccess.set('Profile updated successfully!');
        setTimeout(() => this.saveSuccess.set(''), 3000);
      },
      error: err => {
        this.saveError.set(err.error?.message || 'Failed to update profile.');
        this.saving.set(false);
      }
    });
  }

  getStatusClass(status: string): string {
    const map: any = { ACTIVE: 'badge-success', INACTIVE: 'badge-danger', PENDING: 'badge-warning' };
    return map[status] || 'badge-default';
  }

  private loadData() {
    this.loading.set(true);
    const user = this.authService.currentUser();
    const role = user?.role;

    this.courseService.getAll().subscribe({
      next: data => this.courseCount.set(data.length),
      error: () => this.courseCount.set(0)
    });

    if (role === 'STUDENT') {
      this.studentCount.set('N/A');
      if (user?.id) {
        this.studentService.getByUserId(user.id).subscribe({
          next: student => {
            this.studentProfile.set(student);
            this.courseService.getEnrollmentsByStudent(student.id).subscribe({
              next: data => { this.enrollmentCount.set(data.length); this.loading.set(false); },
              error: () => { this.enrollmentCount.set(0); this.loading.set(false); }
            });
          },
          error: () => { this.studentProfile.set(null); this.loading.set(false); }
        });
      } else {
        this.loading.set(false);
      }
    } else {
      this.studentService.getAll().subscribe({
        next: data => this.studentCount.set(data.length),
        error: () => this.studentCount.set(0)
      });
      this.courseService.getEnrollments().subscribe({
        next: data => { this.enrollmentCount.set(data.length); this.loading.set(false); },
        error: () => { this.enrollmentCount.set(0); this.loading.set(false); }
      });
    }
  }
}
