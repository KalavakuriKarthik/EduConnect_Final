import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { StudentService, Student } from '../../core/student.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-students',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './students.html',
  styleUrl: './students.css'
})
export class StudentsComponent implements OnInit {
  students: Student[] = [];
  filtered: Student[] = [];
  loading = true;
  error = '';
  search = '';
  showModal = false;
  saving = false;
  modalError = '';

  selectedStudent: Student | null = null;
  docs: any[] = [];
  docsLoading = false;

  form = { name: '', email: '', phone: '', dob: '', gender: 'MALE', address: '', userId: null as number | null };

  constructor(private studentService: StudentService, private http: HttpClient) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.studentService.getAll().subscribe({
      next: data => { this.students = data; this.filtered = data; this.loading = false; },
      error: () => { this.error = 'Failed to load students.'; this.loading = false; }
    });
  }

  onSearch() {
    const q = this.search.toLowerCase();
    this.filtered = this.students.filter(s =>
      s.name.toLowerCase().includes(q) || (s.email || '').toLowerCase().includes(q)
    );
  }

  loadDocs(student: Student) {
    this.selectedStudent = student;
    this.docsLoading = true;
    this.docs = [];
    this.http.get<any[]>(`${environment.apiUrl}/api/students/${(student as any).studentId || student.id}/documents`).subscribe({
      next: d => { this.docs = d; this.docsLoading = false; },
      error: () => { this.docs = []; this.docsLoading = false; }
    });
  }

  openModal() {
    this.form = { name: '', email: '', phone: '', dob: '', gender: 'MALE', address: '', userId: null };
    this.modalError = '';
    this.showModal = true;
  }

  closeModal() { this.showModal = false; }

  save() {
    if (!this.form.name || !this.form.dob) { this.modalError = 'Name and Date of Birth are required.'; return; }
    this.saving = true;
    this.modalError = '';
    this.studentService.create(this.form).subscribe({
      next: () => { this.saving = false; this.showModal = false; this.load(); },
      error: err => { this.modalError = err.error?.message || 'Failed to save.'; this.saving = false; }
    });
  }

  getStatusClass(status: string): string {
    const map: any = { ACTIVE: 'badge-success', INACTIVE: 'badge-danger', SUSPENDED: 'badge-warning', GRADUATED: 'badge-info' };
    return map[status] || 'badge-default';
  }

  getVerificationClass(status: string): string {
    const map: any = { VERIFIED: 'badge-success', REJECTED: 'badge-danger', PENDING: 'badge-warning' };
    return map[status] || 'badge-default';
  }
}
