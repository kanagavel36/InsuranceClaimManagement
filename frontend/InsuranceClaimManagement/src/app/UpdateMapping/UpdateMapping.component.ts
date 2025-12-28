import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PolicyService } from '../Policy.service';
import { User } from '../Model/User';
import { Policy } from '../Model/Policy';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-mapping',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './UpdateMapping.component.html',
  styleUrls: ['./UpdateMapping.component.css']
})
export class UpdateMappingComponent implements OnInit {

  searchId: any = '';
  isMappingFound: boolean = false;
  serverErrorMessage: string = '';

  users: User[] = [];
  policies: Policy[] = [];

  mapping: any = {
    userPolicyMappingId: 0,
    userId: 0,
    policyId: 0,
    policyTakenDate: '',
    isActive: true
  };

  constructor(
    private policyService: PolicyService,
    private router: Router,
    private route: ActivatedRoute
  ) { }

  ngOnInit() {
    this.loadDropdownData();

    this.route.queryParams.subscribe(params => {
      if (params['id']) {
        this.searchId = params['id'];
        this.searchMapping();
      }
    });
  }

loadDropdownData() {
  this.policyService.getAllUsersWithDetails().subscribe({
    next: (data: User[]) => {
      this.users = data.filter(u => u.userTypeId === 3);
      console.log("Filtered Customers for Update:", this.users);
    },
    error: (err) => console.error('Error fetching users', err)
  });
  this.policyService.fetchPolicy().subscribe(data => this.policies = data);
}

  searchMapping() {
    this.serverErrorMessage = '';
    if (!this.searchId) {
      this.serverErrorMessage = 'Please enter a Mapping ID to search.';
      return;
    }

    this.policyService.findUserPolicyMappingById(this.searchId).subscribe({
      next: (data) => {
        if (data) {
          this.mapping = data;
          this.isMappingFound = true;
          this.serverErrorMessage = '';
        } else {
          this.handleNotFound();
        }
      },
      error: () => this.handleNotFound()
    });
  }

  handleNotFound() {
    this.isMappingFound = false;
    this.serverErrorMessage = `Assignment ID ${this.searchId} not found.`;
    this.resetMappingData();
  }

  onUpdate(form: NgForm) {
    this.serverErrorMessage = '';

    Swal.fire({
      title: 'Update Assignment?',
      text: "Save changes to this record?",
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#193ea1',
      confirmButtonText: 'Yes, Update'
    }).then((result) => {
      if (result.isConfirmed) {
        this.policyService.updateUserPolicyMapping(this.mapping).subscribe({
          next: () => {
            Swal.fire({
              title: 'Success!',
              text: 'Assignment updated successfully.',
              icon: 'success',
              timer: 1500,
              showConfirmButton: false
            }).then(() => this.router.navigate(['/ClaimInsurance/fetch-Mapping']));
          },
          error: (err) => {
            // Error shows at bottom
            this.serverErrorMessage = err.error?.message || 'Backend Error: Update failed.';
          }
        });
      }
    });
  }

  clearForm() {
    this.searchId = '';
    this.isMappingFound = false;
    this.serverErrorMessage = '';
    this.resetMappingData();
  }

  resetMappingData() {
    this.mapping = { userPolicyMappingId: 0, userId: 0, policyId: 0, policyTakenDate: '', isActive: true };
  }
}