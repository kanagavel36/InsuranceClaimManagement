import { Component, OnInit } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { PolicyService } from '../Policy.service';
import { Router } from '@angular/router';
import { Policy } from '../Model/Policy';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-AddPolicy',
  templateUrl: './AddPolicy.component.html',
  styleUrls: ['./AddPolicy.component.css'],
  standalone: true,
  imports: [FormsModule, CommonModule],
})
export class AddPolicyComponent implements OnInit {
  serverErrorMessage: string = '';

  constructor(private policyService: PolicyService, private router: Router) {}

  ngOnInit() {}

  submit(form: NgForm) {
    this.serverErrorMessage = ''; 

    if (form.valid) {
      const newPolicy: Policy = {
        ...form.value,
        isActive: form.value.isActive === null ? false : form.value.isActive,
      };

      this.policyService.addPolicy(newPolicy).subscribe({
        next: (response) => {
          Swal.fire({
            title: 'Added Successfully!',
            text: 'New Policy has been registered.',
            icon: 'success',
            confirmButtonText: 'OK',
            confirmButtonColor: '#1E3A8A',
          }).then((result) => {
            if (result.isConfirmed) {
              this.router.navigate(['/ClaimInsurance/fetch-policy']);
            }
          });
        },
        error: (err) => {
          this.serverErrorMessage = err.error?.message || 'Server Error: Unable to add policy.';
          console.error('Backend Error:', err);
        },
      });
    }
  }
}