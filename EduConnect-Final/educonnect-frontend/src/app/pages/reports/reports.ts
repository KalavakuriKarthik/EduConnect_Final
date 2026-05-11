import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-reports',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reports.html',
  styleUrl: './reports.css'
})
export class ReportsComponent implements OnInit {
  reports: any[] = [];
  loading = true;
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get<any[]>(`${environment.apiUrl}/api/reports`).subscribe({
      next: d => { this.reports = d; this.loading = false; },
      error: () => { this.error = 'Failed to load reports.'; this.loading = false; }
    });
  }

  getScopeClass(s: string) {
    const m: any = { COURSE: 'badge-primary', ASSESSMENT: 'badge-warning', PROGRAM: 'badge-purple', COMPLIANCE: 'badge-success', STUDENT: 'badge-info', CONTENT: 'badge-default', OVERALL: 'badge-danger' };
    return m[s] || 'badge-default';
  }

  getStatusClass(s: string) {
    const m: any = { GENERATED: 'badge-success', ARCHIVED: 'badge-default', DRAFT: 'badge-warning' };
    return m[s] || 'badge-default';
  }
}
