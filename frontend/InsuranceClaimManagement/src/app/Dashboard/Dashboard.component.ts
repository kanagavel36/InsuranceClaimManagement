import { Component, OnInit } from '@angular/core';
import { Router, RouterLinkWithHref, RouterOutlet } from "@angular/router";
import { CommonModule } from '@angular/common';
import { User } from '../Model/User'; 
import { PolicyService } from '../Policy.service';
import { LoggerService } from '../Logger.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-Dashboard',
  templateUrl: './Dashboard.component.html',
  styleUrls: ['./Dashboard.component.css'],
  standalone: true,
  imports: [RouterOutlet, RouterLinkWithHref, CommonModule],
})
export class DashboardComponent implements OnInit {
  profileImgUrl: string | null = null;
  logUser: User | null = null; 
  userName: string = '';
  userEmail: string = '';
  userTypeId: number | null = null; 
  showUserPopup = false;
  loginTime: string | null = '';
    isMobileMenuOpen = false;

  toggleMobileMenu() {
    this.isMobileMenuOpen = !this.isMobileMenuOpen;
  }

  closeMobileMenu() {
    this.isMobileMenuOpen = false;
  }


  constructor(
    public policyService: PolicyService, 
    private router: Router,
    private loggerService: LoggerService
  ) { }

  ngOnInit() {
    this.checkSessionAndLoadUser();
    this.loginTime = this.policyService.getLoginTime();
  }

  checkSessionAndLoadUser() {
    if (this.policyService.isLoggedIn()) {
      const email = this.policyService.getUserEmail();
      
      this.policyService.getAllUsersWithDetails().subscribe({
        next: (users: User[]) => {
          const foundUser = users.find(u => u.userEmail === email);
          
          if (foundUser) {
            this.logUser = foundUser;
            this.userName = foundUser.userDetails?.fullName || 'User';
            this.userEmail = foundUser.userEmail;
            this.userTypeId = foundUser.userTypeId;
            if (foundUser.userDetails?.profileImageUrl) {
              this.profileImgUrl = `http://localhost:8080/uploads/profile_pics/${foundUser.userDetails.profileImageUrl}`;
            }
            
            localStorage.setItem('userName', this.userName);
            localStorage.setItem('userType', this.userTypeId.toString());
          }
        },
        error: (err) => console.error('Error fetching user details', err)
      });
    } else {
      this.router.navigate(['']);
    }
  }

  toggleUserPopup() {
    this.showUserPopup = !this.showUserPopup;
  }

  logout() {
    this.policyService.logout();
    this.showUserPopup = false;
  }
  onFileSelected(event: any) {
    const file: File = event.target.files[0];
    const userId = Number(localStorage.getItem('userId'));

    if (file && userId) {
      this.policyService.uploadProfileImage(file, userId).subscribe({
        next: (res:any) => {
          this.checkSessionAndLoadUser();
        },
      });
    }
  }
}