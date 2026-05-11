import { Injectable, signal } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class LoadingService {
  private count = 0;
  isLoading = signal(false);

  increment() {
    this.count++;
    this.isLoading.set(true);
  }

  decrement() {
    this.count = Math.max(0, this.count - 1);
    if (this.count === 0) this.isLoading.set(false);
  }
}
