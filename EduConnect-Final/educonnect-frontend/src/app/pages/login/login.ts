import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {
  email = '';
  password = '';
  loading = false;
  error = '';

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit() {
    if (!this.email || !this.password) return;
    
    this.loading = true;
    this.error = '';
    
    console.log('Starting login for:', this.email);
    const startTime = Date.now();
    
    // Set a manual timeout of 10 seconds
    const timeoutId = setTimeout(() => {
      this.loading = false;
      this.error = 'Login is taking too long. Please check if the backend server is running on http://localhost:8089';
      console.error('Login timeout after 10 seconds');
    }, 10000);

    this.authService.login(this.email, this.password).subscribe({
      next: (response) => {
        clearTimeout(timeoutId);
        const duration = Date.now() - startTime;
        console.log(`Login successful in ${duration}ms:`, response);
        this.loading = false;
        this.router.navigate(['/dashboard']);
      },
      error: (err) => {
        clearTimeout(timeoutId);
        const duration = Date.now() - startTime;
        console.error(`Login failed after ${duration}ms:`, err);
        this.loading = false;
        
        if (err.name === 'TimeoutError') {
          this.error = 'Login timeout. Please check if the backend is running and try again.';
        } else if (err.status === 0) {
          this.error = 'Cannot connect to server. Please check if the backend is running on http://localhost:8089';
        } else if (err.status === 401) {
          this.error = 'Invalid email or password';
        } else if (err.status >= 500) {
          this.error = 'Server error. Please try again later.';
        } else {
          this.error = err.error?.message || `Login failed (${err.status}). Please try again.`;
        }
      }
    });
  }
}
