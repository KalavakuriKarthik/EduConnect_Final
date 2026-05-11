import { Routes } from '@angular/router';
import { authGuard } from './core/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'login',    loadComponent: () => import('./pages/login/login').then(m => m.LoginComponent) },
  { path: 'register', loadComponent: () => import('./pages/register/register').then(m => m.RegisterComponent) },
  { path: 'dashboard',     canActivate: [authGuard], loadComponent: () => import('./pages/dashboard/dashboard').then(m => m.DashboardComponent) },
  { path: 'students',      canActivate: [authGuard], loadComponent: () => import('./pages/students/students').then(m => m.StudentsComponent) },
  { path: 'courses',       canActivate: [authGuard], loadComponent: () => import('./pages/courses/courses').then(m => m.CoursesComponent) },
  { path: 'content',       canActivate: [authGuard], loadComponent: () => import('./pages/content/content').then(m => m.ContentComponent) },
  { path: 'assessments',   canActivate: [authGuard], loadComponent: () => import('./pages/assessments/assessments').then(m => m.AssessmentsComponent) },
  { path: 'compliance',    canActivate: [authGuard], loadComponent: () => import('./pages/compliance/compliance').then(m => m.ComplianceComponent) },
  { path: 'reports',       canActivate: [authGuard], loadComponent: () => import('./pages/reports/reports').then(m => m.ReportsComponent) },
  { path: 'notifications', canActivate: [authGuard], loadComponent: () => import('./pages/notifications/notifications').then(m => m.NotificationsComponent) },
  { path: 'users',         canActivate: [authGuard], loadComponent: () => import('./pages/users/users').then(m => m.UsersComponent) },
  { path: 'enrollments',   canActivate: [authGuard], loadComponent: () => import('./pages/enrollments/enrollments').then(m => m.EnrollmentsComponent) },
  { path: '**', redirectTo: 'dashboard' }
];
