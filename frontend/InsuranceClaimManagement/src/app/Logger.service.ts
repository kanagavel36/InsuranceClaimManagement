import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class LoggerService {

  private baseUrl = 'http://localhost:8080/user'; 

  constructor(private http: HttpClient) { }

  // Login
  logLogin(userEmail: string) {
    const logData = { email: userEmail };
    this.http.post(`${this.baseUrl}/log-login`, logData).subscribe({
      next: () => console.log('Login logged'),
      error: (err) => console.error('Login log failed', err)
    });
  }

  // Logout
  logLogout(userEmail: string) {
    const logData = { email: userEmail };
    this.http.post(`${this.baseUrl}/log-logout`, logData).subscribe({
      next: () => console.log('Logout logged'),
      error: (err) => console.error('Logout log failed', err)
    });
  }
}