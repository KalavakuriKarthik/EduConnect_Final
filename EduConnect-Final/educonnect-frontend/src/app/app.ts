import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive, NavigationEnd, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from './core/auth.service';
import { LoadingService } from './core/loading.service';
import { filter } from 'rxjs/operators';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive, CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  pageTitle = 'Dashboard';

  private pageTitles: Record<string, string> = {
    '/dashboard':    'Dashboard',
    '/students':     'Students',
    '/courses':      'Courses',
    '/enrollments':  'Enrollments',
    '/content':      'Learning Content',
    '/assessments':  'Assessments',
    '/compliance':   'Compliance & Audit',
    '/reports':      'Reports & Analytics',
    '/notifications':'Notifications',
    '/users':        'User Management',
  };

  constructor(public authService: AuthService, public loadingService: LoadingService, private router: Router) {
    this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe((e: any) => {
      this.pageTitle = this.pageTitles[e.urlAfterRedirects] || 'EduConnect';
    });
  }

  get role(): string {
    return this.authService.currentUser()?.role || '';
  }

  get initials(): string {
    const name = this.authService.currentUser()?.name || '';
    return name.split(' ').map(n => n[0]).join('').toUpperCase().slice(0, 2);
  }

  get roleBadgeClass(): string {
    const map: Record<string, string> = {
      STUDENT: 'badge-primary',
      TEACHER: 'badge-success',
      ADMIN: 'badge-danger',
      PROGRAM_MANAGER: 'badge-purple',
      COMPLIANCE_OFFICER: 'badge-warning',
      GOVERNMENT_AUDITOR: 'badge-info',
    };
    return map[this.role] || 'badge-default';
  }
}
