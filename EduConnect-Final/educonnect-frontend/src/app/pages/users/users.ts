import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { AuthService } from '../../core/auth.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './users.html',
  styleUrl: './users.css'
})
export class UsersComponent implements OnInit {
  users: any[] = [];
  filtered: any[] = [];
  loading = true;
  error = '';
  errorDetail = '';
  search = '';
  roleFilter = 'ALL';
  statusFilter = 'ALL';

  roles = ['ALL', 'STUDENT', 'TEACHER', 'ADMIN', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER', 'GOVERNMENT_AUDITOR'];
  statuses = ['ALL', 'ACTIVE', 'INACTIVE', 'SUSPENDED'];

  selectedUser: any = null;
  auditLogs: any[] = [];
  logsLoading = false;

  constructor(private http: HttpClient, public authService: AuthService) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.error = '';
    this.errorDetail = '';

    this.http.get<any[]>(`${environment.apiUrl}/api/users`).subscribe({
      next: d => {
        const currentId = this.authService.currentUser()?.id;
        this.users = d.sort((a, b) => {
          const aId = a.userId ?? a.id;
          const bId = b.userId ?? b.id;
          if (aId === currentId) return -1;
          if (bId === currentId) return 1;
          return (a.name || '').localeCompare(b.name || '');
        });
        this.applyFilters();
        this.loading = false;
      },
      error: (err: HttpErrorResponse) => {
        this.loading = false;
        if (err.status === 401) {
          this.error = 'Unauthorized (401) — your session may have expired. Please log out and log in again.';
        } else if (err.status === 403) {
          this.error = 'Access Denied (403) — your role does not have permission to view users.';
        } else if (err.status === 0) {
          this.error = 'Cannot reach the server. Make sure the API Gateway is running on http://localhost:8089.';
        } else {
          this.error = `Error ${err.status}: ${err.statusText || 'Failed to load users.'}`;
        }
        this.errorDetail = err.error?.message || err.error?.error || '';
      }
    });
  }

  applyFilters() {
    const q = this.search.toLowerCase();
    this.filtered = this.users.filter(u => {
      const matchSearch = !q ||
        u.name?.toLowerCase().includes(q) ||
        u.email?.toLowerCase().includes(q) ||
        u.role?.toLowerCase().includes(q) ||
        (u.phone || '').toLowerCase().includes(q);
      const matchRole   = this.roleFilter   === 'ALL' || u.role   === this.roleFilter;
      const matchStatus = this.statusFilter === 'ALL' || u.status === this.statusFilter;
      return matchSearch && matchRole && matchStatus;
    });
  }

  onSearch()                  { this.applyFilters(); }
  onRoleFilter(role: string)  { this.roleFilter   = role; this.applyFilters(); }
  onStatusFilter(s: string)   { this.statusFilter = s;    this.applyFilters(); }

  isCurrentUser(u: any): boolean {
    return (u.userId ?? u.id) === this.authService.currentUser()?.id;
  }

  countByRole(role: string): number {
    if (role === 'ALL') return this.users.length;
    return this.users.filter(u => u.role === role).length;
  }

  loadAuditLogs(user: any) {
    this.selectedUser = user;
    this.logsLoading  = true;
    this.auditLogs    = [];
    const uid = user.userId ?? user.id;
    this.http.get<any[]>(`${environment.apiUrl}/api/users/${uid}/audit-logs`).subscribe({
      next: d  => { this.auditLogs = d; this.logsLoading = false; },
      error: () => { this.auditLogs = []; this.logsLoading = false; }
    });
  }

  getRoleClass(r: string) {
    const m: any = {
      STUDENT: 'badge-primary', TEACHER: 'badge-success', ADMIN: 'badge-danger',
      PROGRAM_MANAGER: 'badge-purple', COMPLIANCE_OFFICER: 'badge-warning', GOVERNMENT_AUDITOR: 'badge-info'
    };
    return m[r] || 'badge-default';
  }

  getStatusClass(s: string) {
    const m: any = { ACTIVE: 'badge-success', INACTIVE: 'badge-danger', SUSPENDED: 'badge-warning' };
    return m[s] || 'badge-default';
  }
}
