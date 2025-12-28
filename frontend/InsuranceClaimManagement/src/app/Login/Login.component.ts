import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PolicyService } from '../Policy.service'; 
import { LoggerService } from '../Logger.service';
import { User } from '../Model/User'; 
import Swal from 'sweetalert2';

@Component({
  selector: 'app-Login',
  templateUrl: './Login.component.html',
  styleUrls: ['./Login.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class LoginComponent implements OnInit {
  email: string = ''; 
  password: string = '';
  isLoading: boolean = false;
  loginError: boolean = false;
  errorMessage: string = '';

  constructor(
    private router: Router, 
    private policyService: PolicyService,
    private loggerService: LoggerService
  ) {}

  // Login
  onLogin() {
    if (!this.email.trim() || !this.password.trim()) {
      this.loginError = true;
      this.errorMessage = 'Please enter both email and password';
      return;
    }
    this.isLoading = true;
    this.loginError = false;
    setTimeout(() => {
    this.policyService.getAllUsersWithDetails().subscribe({
      next: (users: User[]) => {
        const validUser = users.find(u => 
          u.userEmail === this.email && 
          u.userPassword === this.password
        );

        if (validUser) {
          if (!validUser.isActive) {
            this.loginError = true;
            this.errorMessage = 'Your account is deactivated. Contact Admin.';
            this.isLoading = false;
            return;
          }

          // Storage
          localStorage.setItem('isLoggedIn', 'true');
          localStorage.setItem('userEmail', validUser.userEmail);
          localStorage.setItem('userName', validUser.userDetails?.fullName || 'User');
          localStorage.setItem('userId', validUser.userId?.toString() || '');
          
          // Store ID for roleGuard compatibility
          localStorage.setItem('userType', validUser.userTypeId.toString()); 

          this.policyService.setLoginTime(); 
          this.loggerService.logLogin(this.email); 
            Swal.fire({
            title: 'Login Successful!',
            text: `Welcome back, ${validUser.userDetails?.fullName || 'User'}!`,
            icon: 'success',
            timer: 1000,
            showConfirmButton: false,
            timerProgressBar: true
          }).then(() => {
            this.router.navigate(['/ClaimInsurance']);
          });
        } else {
          this.loginError = true;
          this.errorMessage = 'Invalid email or password';
        }
        this.isLoading = false;
      },
      error: (error) => {
        this.loginError = true;
        this.errorMessage = 'Server connection failed.';
        this.isLoading = false;
      }
    });
  },1000);
  }
  
  ngOnInit() {}
}