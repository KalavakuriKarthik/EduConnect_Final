import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../core/auth.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-notifications',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './notifications.html',
  styleUrl: './notifications.css'
})
export class NotificationsComponent implements OnInit {
  notifications: any[] = [];
  loading = true;
  error = '';

  constructor(private http: HttpClient, public authService: AuthService) {}

  ngOnInit() {
    const userId = this.authService.currentUser()?.id;
    this.http.get<any[]>(`${environment.apiUrl}/api/notifications/user/${userId}`).subscribe({
      next: d => { this.notifications = d; this.loading = false; },
      error: () => { this.error = 'Failed to load notifications.'; this.loading = false; }
    });
  }

  getCategoryClass(cat: string) {
    const m: any = { COURSE: 'course', ASSESSMENT: 'assessment', COMPLIANCE: 'compliance', PROGRAM: 'program' };
    return m[cat] || 'default';
  }

  getCategoryBadge(cat: string) {
    const m: any = { COURSE: 'badge-primary', ASSESSMENT: 'badge-warning', COMPLIANCE: 'badge-success', PROGRAM: 'badge-purple' };
    return m[cat] || 'badge-default';
  }
}
