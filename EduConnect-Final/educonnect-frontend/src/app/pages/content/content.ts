import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../core/auth.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-content',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './content.html',
  styleUrl: './content.css'
})
export class ContentComponent implements OnInit {
  contents: any[] = [];
  filtered: any[] = [];
  loading = true;
  error = '';
  search = '';
  showModal = false;
  saving = false;
  modalError = '';
  form = { courseId: null as number|null, title: '', type: 'PDF', fileUri: '', description: '', uploadedBy: null as number|null };
  types = ['PDF','VIDEO','QUIZ','DOCUMENT','PRESENTATION','AUDIO'];

  constructor(private http: HttpClient, public authService: AuthService) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.http.get<any[]>(`${environment.apiUrl}/api/contents`).subscribe({
      next: d => { this.contents = d; this.filtered = d; this.loading = false; },
      error: () => { this.error = 'Failed to load content.'; this.loading = false; }
    });
  }

  onSearch() {
    const q = this.search.toLowerCase();
    this.filtered = this.contents.filter(c => c.title?.toLowerCase().includes(q) || c.type?.toLowerCase().includes(q));
  }

  canCreate() { return ['TEACHER','ADMIN'].includes(this.authService.currentUser()?.role || ''); }

  openModal() { this.form = { courseId: null, title: '', type: 'PDF', fileUri: '', description: '', uploadedBy: this.authService.currentUser()?.id || null }; this.modalError = ''; this.showModal = true; }
  closeModal() { this.showModal = false; }

  save() {
    if (!this.form.title || !this.form.courseId || !this.form.fileUri) { this.modalError = 'Course ID, Title and File URI are required.'; return; }
    this.saving = true;
    this.http.post(`${environment.apiUrl}/api/contents`, this.form).subscribe({
      next: () => { this.saving = false; this.showModal = false; this.load(); },
      error: err => { this.modalError = err.error?.message || 'Failed to save.'; this.saving = false; }
    });
  }

  getTypeClass(type: string) {
    const m: any = { PDF: 'badge-danger', VIDEO: 'badge-primary', QUIZ: 'badge-warning', DOCUMENT: 'badge-info', PRESENTATION: 'badge-purple', AUDIO: 'badge-success' };
    return m[type] || 'badge-default';
  }

  getStatusClass(s: string) {
    const m: any = { ACTIVE: 'badge-success', ARCHIVED: 'badge-danger', DRAFT: 'badge-warning', INACTIVE: 'badge-default' };
    return m[s] || 'badge-default';
  }
}
