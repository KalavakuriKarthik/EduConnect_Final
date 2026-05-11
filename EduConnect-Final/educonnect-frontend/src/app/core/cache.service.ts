import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { tap, shareReplay } from 'rxjs/operators';

interface CacheEntry {
  data: any;
  expiry: number;
}

@Injectable({ providedIn: 'root' })
export class CacheService {
  private cache = new Map<string, CacheEntry>();
  private inflight = new Map<string, Observable<any>>();
  private TTL = 60000; // 60 seconds

  constructor(private http: HttpClient) {}

  get<T>(url: string): Observable<T> {
    // return cached data if still valid
    const cached = this.cache.get(url);
    if (cached && Date.now() < cached.expiry) {
      return of(cached.data as T);
    }

    // return in-flight request if already pending
    if (this.inflight.has(url)) {
      return this.inflight.get(url) as Observable<T>;
    }

    // make new request, cache result, share among subscribers
    const req$ = this.http.get<T>(url).pipe(
      tap(data => {
        this.cache.set(url, { data, expiry: Date.now() + this.TTL });
        this.inflight.delete(url);
      }),
      shareReplay(1)
    );

    this.inflight.set(url, req$);
    return req$;
  }

  // call this after create/update/delete to force fresh fetch
  invalidate(urlPrefix: string) {
    this.cache.forEach((_, key) => {
      if (key.includes(urlPrefix)) {
        this.cache.delete(key);
        this.inflight.delete(key);
      }
    });
  }

  clear() {
    this.cache.clear();
    this.inflight.clear();
  }
}
