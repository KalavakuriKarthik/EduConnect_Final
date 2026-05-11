import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-compliance',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './compliance.html',
  styleUrl: './compliance.css'
})
export class ComplianceComponent implements OnInit {
  records: any[] = [];
  audits: any[] = [];
  loading = true;
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get<any[]>(`${environment.apiUrl}/api/compliance/records`).subscribe({
      next: d => { this.records = d; this.loading = false; },
      error: () => { this.error = 'Failed to load compliance records.'; this.loading = false; }
    });
    this.http.get<any[]>(`${environment.apiUrl}/api/audits`).subscribe({
      next: d => { this.audits = d; },
      error: () => {}
    });
  }

  // COMPLIANT | NON_COMPLIANT | PARTIALLY_COMPLIANT | UNDER_REVIEW
  getResultClass(r: string) {
    const m: any = { COMPLIANT: 'badge-success', NON_COMPLIANT: 'badge-danger', PARTIALLY_COMPLIANT: 'badge-warning', UNDER_REVIEW: 'badge-info' };
    return m[r] || 'badge-default';
  }

  // PENDING | REVIEWED | CLOSED | ESCALATED
  getComplianceStatusClass(s: string) {
    const m: any = { PENDING: 'badge-warning', REVIEWED: 'badge-info', CLOSED: 'badge-success', ESCALATED: 'badge-danger' };
    return m[s] || 'badge-default';
  }

  // PLANNED | IN_PROGRESS | COMPLETED | CANCELLED | ESCALATED
  getAuditStatusClass(s: string) {
    const m: any = { PLANNED: 'badge-info', IN_PROGRESS: 'badge-warning', COMPLETED: 'badge-success', CANCELLED: 'badge-default', ESCALATED: 'badge-danger' };
    return m[s] || 'badge-default';
  }
}
