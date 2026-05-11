import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/auth.service';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class RegisterComponent {
  name = '';
  email = '';
  password = '';
  role = 'STUDENT';
  phone = '';
  dob = '';
  gender = 'MALE';
  address = '';
  loading = false;
  error = '';
  success = '';

  roles = ['STUDENT', 'TEACHER', 'ADMIN', 'PROGRAM_MANAGER', 'COMPLIANCE_OFFICER'];

  constructor(private authService: AuthService, private router: Router, private http: HttpClient) {}

  onSubmit() {
    if (!this.name || !this.email || !this.password) return;
    if (this.role === 'STUDENT' && !this.dob) { this.error = 'Date of Birth is required for students.'; return; }

    this.loading = true;
    this.error = '';

    this.authService.register({
      name: this.name, email: this.email,
      password: this.password, role: this.role, phone: this.phone
    }).subscribe({
      next: (user: any) => {
        if (this.role === 'STUDENT') {
          // Auto-login to get token, then create student profile
          this.authService.login(this.email, this.password).subscribe({
            next: () => {
              this.http.post(`${environment.apiUrl}/api/students`, {
                name: this.name,
                email: this.email,
                phone: this.phone,
                dob: this.dob,
                gender: this.gender,
                address: this.address,
                userId: user.userId
              }).subscribe({
                next: () => {
                  this.success = 'Account created! Redirecting to dashboard...';
                  setTimeout(() => this.router.navigate(['/dashboard']), 1500);
                },
                error: () => {
                  this.success = 'Account created! Redirecting to login...';
                  setTimeout(() => this.router.navigate(['/login']), 1500);
                }
              });
            },
            error: () => {
              this.success = 'Account created! Please login.';
              setTimeout(() => this.router.navigate(['/login']), 1500);
            }
          });
        } else {
          this.success = 'Account created! Redirecting to login...';
          setTimeout(() => this.router.navigate(['/login']), 1500);
        }
        this.loading = false;
      },
      error: err => {
        this.error = err.error?.message || 'Registration failed. Please try again.';
        this.loading = false;
      }
    });
  }
}
