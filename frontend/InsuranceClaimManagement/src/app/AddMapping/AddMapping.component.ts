import { Component, OnInit } from '@angular/core';
import { PolicyService } from '../Policy.service';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { User } from '../Model/User';

@Component({
  selector: 'app-add-mapping',
  templateUrl: './AddMapping.component.html',
  styleUrls: ['./AddMapping.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class AddMappingComponent implements OnInit {
  
  mapping: any = {
    userId: 0,
    policyIds: [], 
    policyTakenDate: new Date().toISOString().split('T')[0],
    isActive: true
  };

  users: User[] = [];
  policies: any[] = [];
  isLoading: boolean = false;
  serverErrorMessage: string = '';

  constructor(private service: PolicyService) {}

  ngOnInit() {
    this.loadDropdowns();
  }

  loadDropdowns() {
     this.service.getAllUsersWithDetails().subscribe({
    next: (res: User[]) => {
      this.users = res.filter(u => u.userTypeId === 3); 
      console.log("Only Customers loaded:", this.users);
    },
    error: (err) => console.error('Error fetching users', err)
  });

    this.service.fetchPolicy().subscribe({
      next: (res) => this.policies = res,
      error: (err) => console.error('Error fetching policies', err)
    });
  }

  onSubmit(form: NgForm) {
    this.serverErrorMessage = '';

    if (form.invalid || this.mapping.userId === 0 || this.mapping.policyIds.length === 0) {
      return; 
    }

    this.isLoading = true;
    let successCount = 0;
    const totalRequests = this.mapping.policyIds.length;

    this.mapping.policyIds.forEach((pId: number) => {
      const payload = {
        userId: this.mapping.userId,
        policyId: pId,
        policyTakenDate: this.mapping.policyTakenDate,
        isActive: this.mapping.isActive
      };

      this.service.addUserPolicyMapping(payload).subscribe({
        next: () => {
          successCount++;
          if (successCount === totalRequests) {
            this.isLoading = false;
            Swal.fire({
              icon: 'success',
              title: 'Assignment Complete!',
              text: `${successCount} policy assignment(s) successfully created.`,
              confirmButtonColor: '#193ea1'
            });
            this.resetForm(form);
          }
        },
        error: (err) => {
          this.isLoading = false;
          this.serverErrorMessage = err.error?.message || 'Server Error: One or more assignments failed.';
        }
      });
    });
  }

  resetForm(form: NgForm) {
    this.serverErrorMessage = '';
    form.resetForm();
    this.mapping = {
      userId: 0,
      policyIds: [],
      policyTakenDate: new Date().toISOString().split('T')[0],
      isActive: true
    };
  }
}