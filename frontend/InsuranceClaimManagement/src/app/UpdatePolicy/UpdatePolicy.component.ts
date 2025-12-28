import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Policy } from '../Model/Policy';
import Swal from 'sweetalert2';
import { PolicyService } from '../Policy.service';

@Component({
  selector: 'app-update-policy',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './UpdatePolicy.component.html',
  styleUrls: ['./UpdatePolicy.component.css']
})
export class UpdatePolicyComponent implements OnInit {
  searchId: any = '';
  isPolicyFound: boolean = false;
  serverErrorMessage: string = '';
  
  policyData: Policy = {
    policyId: 0,
    policyName: '',
    coverageAmount: 0,
    monthlyPayableAmount: 0,
    claimActivationPeriodMonths: 0,
    policyDescription: '',
    isActive: false
  };

  constructor(private policyService: PolicyService, private router: Router, private route: ActivatedRoute) {}

  ngOnInit() {
    this.route.queryParams.subscribe(params => {
      if (params['id']) {
        this.searchId = params['id'];
        this.searchPolicy();
      }
    });
  }

  searchPolicy() {
    this.serverErrorMessage = ''; 
    if (!this.searchId) {
      this.serverErrorMessage = 'Please enter a Policy ID to search.';
      return;
    }

    this.policyService.fetchPolicyById(this.searchId).subscribe({
      next: (data) => {
        if (data) {
          this.policyData = data;
          this.isPolicyFound = true;
          this.serverErrorMessage = '';
        } else {
          this.handleNotFound();
        }
      },
      error: (err) => {
        this.handleNotFound();
      }
    });
  }

  handleNotFound() {
    this.isPolicyFound = false;
    this.serverErrorMessage = `Policy with ID ${this.searchId} not found.`;
    this.resetPolicyData();
  }

  update(form: NgForm) {
    this.serverErrorMessage = ''; 

    Swal.fire({
      title: 'Update Policy?',
      text: "Save changes to this insurance plan?",
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#193ea1',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Yes, Update'
    }).then((result) => {
      if (result.isConfirmed) {
        this.policyService.updatePolicy(this.policyData).subscribe({
          next: () => {
            Swal.fire({
              title: 'Success!',
              text: 'Policy updated successfully.',
              icon: 'success',
              timer: 1500,
              showConfirmButton: false
            }).then(() => {
              this.router.navigate(['/ClaimInsurance/fetch-policy']);
            });
          },
          error: (err) => {
            this.serverErrorMessage = err.error?.message || 'Backend Error: Update failed.';
          }
        });
      }
    });
  }

  clearForm() {
    this.searchId = '';
    this.isPolicyFound = false;
    this.serverErrorMessage = '';
    this.resetPolicyData();
  }

  resetPolicyData() {
    this.policyData = { 
      policyId: 0, policyName: '', coverageAmount: 0, 
      monthlyPayableAmount: 0, claimActivationPeriodMonths: 0, 
      policyDescription: '', isActive: false 
    };
  }
}