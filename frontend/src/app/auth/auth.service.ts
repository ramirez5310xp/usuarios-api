import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { ApiResponse } from '../core/api-response';

export interface LoginPayload {
  email: string;
  password: string;
}

export interface LoginResult {
  accessToken: string;
  tokenType: string;
  expiresIn: number;
  role: string;
  email: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly storageKey = 'usuarios-api-session';

  login(payload: LoginPayload): Observable<ApiResponse<LoginResult>> {
    return this.http.post<ApiResponse<LoginResult>>('/api/auth/login', payload).pipe(
      tap((response: ApiResponse<LoginResult>) => {
        sessionStorage.setItem(this.storageKey, JSON.stringify(response.data));
        sessionStorage.setItem(`${this.storageKey}-expires`, String(Date.now() + response.data.expiresIn * 1000));
      }),
    );
  }

  get token(): string | null {
    return this.session?.accessToken ?? null;
  }

  get role(): string | null {
    return this.session?.role ?? null;
  }

  get email(): string | null {
    return this.session?.email ?? null;
  }

  get isAuthenticated(): boolean {
    return this.token !== null;
  }

  logout(): void {
    sessionStorage.removeItem(this.storageKey);
    sessionStorage.removeItem(`${this.storageKey}-expires`);
  }

  private get session(): LoginResult | null {
    const value = sessionStorage.getItem(this.storageKey);
    if (!value) return null;
    try {
      const session = JSON.parse(value) as LoginResult;
      const expiry = Number(sessionStorage.getItem(`${this.storageKey}-expires`));
      if (!expiry || Date.now() > expiry) {
        this.logout();
        return null;
      }
      return session;
    } catch {
      this.logout();
      return null;
    }
  }
}
