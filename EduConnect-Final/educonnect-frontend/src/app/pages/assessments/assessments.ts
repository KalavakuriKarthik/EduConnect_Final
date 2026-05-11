
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../core/auth.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-assessments',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './assessments.html',
  styleUrl: './assessments.css'
})
export class AssessmentsComponent implements OnInit {
  assessments: any[] = [];
  filtered: any[] = [];
  loading = true;
  error = '';
  search = '';
  showModal = false;
  saving = false;
  modalError = '';

  selectedAssessment: any = null;
  submissions: any[] = [];
  subsLoading = false;

  progress: any[] = [];
  progressLoading = false;

  form = { courseId: null as number|null, title: '', type: 'ASSIGNMENT', dueDate: '', totalMarks: null as number|null, passingMarks: null as number|null, description: '', createdBy: null as number|null };
  types = ['ASSIGNMENT','EXAM','QUIZ','PROJECT'];

  constructor(private http: HttpClient, public authService: AuthService) {}

  ngOnInit() { this.load(); this.loadProgress(); }

  load() {
    this.loading = true;
    this.http.get<any[]>(`${environment.apiUrl}/api/assessments`).subscribe({
      next: d => { this.assessments = d; this.filtered = d; this.loading = false; },
      error: () => { this.error = 'Failed to load assessments.'; this.loading = false; }
    });
  }

  loadProgress() {
    this.progressLoading = true;
    this.http.get<any[]>(`${environment.apiUrl}/api/progress`).subscribe({
      next: d => { this.progress = d; this.progressLoading = false; },
      error: () => { this.progress = []; this.progressLoading = false; }
    });
  }

  loadSubmissions(assessment: any) {
    this.selectedAssessment = assessment;
    this.subsLoading = true;
    this.submissions = [];
    this.http.get<any[]>(`${environment.apiUrl}/api/submissions/assessment/${assessment.assessmentId || assessment.id}`).subscribe({
      next: d => { this.submissions = d; this.subsLoading = false; },
      error: () => { this.submissions = []; this.subsLoading = false; }
    });
  }

  onSearch() {
    const q = this.search.toLowerCase();
    this.filtered = this.assessments.filter(a => a.title?.toLowerCase().includes(q) || a.type?.toLowerCase().includes(q));
  }

  canCreate() { return ['TEACHER','ADMIN'].includes(this.authService.currentUser()?.role || ''); }

  openModal() {
    this.form = { courseId: null, title: '', type: 'ASSIGNMENT', dueDate: '', totalMarks: null, passingMarks: null, description: '', createdBy: this.authService.currentUser()?.id || null };
    this.modalError = '';
    this.showModal = true;
  }
  closeModal() { this.showModal = false; }

  save() {
    if (!this.form.title || !this.form.courseId) { this.modalError = 'Course ID and Title are required.'; return; }
    this.saving = true;
    this.http.post(`${environment.apiUrl}/api/assessments`, this.form).subscribe({
      next: () => { this.saving = false; this.showModal = false; this.load(); },
      error: err => { this.modalError = err.error?.message || 'Failed to save.'; this.saving = false; }
    });
  }

  getTypeClass(t: string) {
    const m: any = { ASSIGNMENT: 'badge-primary', EXAM: 'badge-danger', QUIZ: 'badge-warning', PROJECT: 'badge-purple' };
    return m[t] || 'badge-default';
  }
  getStatusClass(s: string) {
    const m: any = { ACTIVE: 'badge-success', CLOSED: 'badge-danger', DRAFT: 'badge-warning', ARCHIVED: 'badge-default' };
    return m[s] || 'badge-default';
  }
  getSubmissionStatusClass(s: string) {
    const m: any = { SUBMITTED: 'badge-info', GRADED: 'badge-success', RETURNED: 'badge-warning', LATE: 'badge-danger' };
    return m[s] || 'badge-default';
  }
  getProgressStatusClass(s: string) {
    const m: any = { IN_PROGRESS: 'badge-warning', COMPLETED: 'badge-success', DROPPED: 'badge-danger' };
    return m[s] || 'badge-default';
  }
}
