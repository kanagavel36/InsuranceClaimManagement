import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { User, MasterUserType, MasterGender, MasterCountry, MasterState, MasterCity } from '../Model/User';
import { PolicyService } from '../Policy.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-UpdateUser',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './UpdateUser.component.html',
  styleUrls: ['./UpdateUser.component.css']
})
export class UpdateUserComponent implements OnInit {

  searchId: any = '';
  isUserFound: boolean = false;
  isLoading: boolean = false;
  serverErrorMessage: string = '';
  isRoleVisible: boolean = true; 
  allUserTypes: MasterUserType[] = [];
  availableUserTypes: MasterUserType[] = [];
  
  genders: MasterGender[] = [];
  countries: MasterCountry[] = [];
  states: MasterState[] = [];
  cities: MasterCity[] = [];

  user: User = this.getEmptyUser();

  constructor(
    private policyService: PolicyService, 
    private router: Router, 
    private route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.loadInitialMasterData();
    
    this.route.queryParams.subscribe(params => {
      if (params['id']) {
        this.searchId = params['id'];
        this.searchUser();
      }
    });
  }

  loadInitialMasterData() {
    this.policyService.fetchUserTypes().subscribe({
      next: (data) => {
        this.allUserTypes = data;
        this.checkAccess(); 
      },
      error: (err) => console.error('Error fetching user types', err)
    });

    this.policyService.fetchGenders().subscribe(data => this.genders = data);
    this.policyService.fetchCountries().subscribe(data => this.countries = data);
  }

  checkAccess() {
    const loggedInType = Number(localStorage.getItem('userType'));
    if (loggedInType === 1) { 
      this.isRoleVisible = true;
      this.availableUserTypes = this.allUserTypes;
    } else {
      this.isRoleVisible = false; 
    }
  }

  getEmptyUser(): User {
    return {
      userEmail: '', userPassword: '', userTypeId: 0, isActive: true,
      userDetails: {
        fullName: '', mobileNumber: '', genderId: 0, dateOfBirth: '',
        countryId: 0, stateId: 0, cityId: 0, addressLine: '',
        panNumber: '', aadhaarNumber: '', bankAccountNumber: ''
      }
    };
  }

  searchUser() {
    this.serverErrorMessage = '';
    if (!this.searchId) {
      this.serverErrorMessage = 'Please enter a valid User ID.';
      return;
    }

    this.policyService.getUserWithDetails(this.searchId).subscribe({
      next: (data) => {
        if (data) {
          this.user = data;
          this.isUserFound = true;
          if (this.user.userDetails?.countryId) this.loadStates(this.user.userDetails.countryId);
          if (this.user.userDetails?.stateId) this.loadCities(this.user.userDetails.stateId);
        } else {
          this.handleNotFound();
        }
      },
      error: () => this.handleNotFound()
    });
  }

  handleNotFound() {
    this.isUserFound = false;
    this.serverErrorMessage = `User ID ${this.searchId} not found.`;
    this.user = this.getEmptyUser();
  }

  onCountryChange() {
    const cid = Number(this.user.userDetails?.countryId);
    if (cid) {
      this.loadStates(cid);
      this.user.userDetails!.stateId = 0;
      this.user.userDetails!.cityId = 0;
      this.cities = [];
    }
  }

  onStateChange() {
    const sid = Number(this.user.userDetails?.stateId);
    if (sid) this.loadCities(sid);
    this.user.userDetails!.cityId = 0;
  }

  loadStates(cid: number) { this.policyService.fetchStatesByCountry(cid).subscribe(d => this.states = d); }
  loadCities(sid: number) { this.policyService.fetchCitiesByState(sid).subscribe(d => this.cities = d); }

  updateUser(form: NgForm) {
    this.serverErrorMessage = '';
    if (form.invalid) return;

    const currentId = localStorage.getItem('userId');
    if (currentId) {
      this.user.updatedByUserId = Number(currentId);
    }

    Swal.fire({
      title: 'Save Changes?',
      text: "Update this user profile?",
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#193ea1',
      confirmButtonText: 'Yes, Update'
    }).then((result) => {
      if (result.isConfirmed) {
        this.isLoading = true;
        this.policyService.updateUser(this.user).subscribe({
          next: () => {
            this.isLoading = false;
            Swal.fire({ title: 'Success!', text: 'Profile Updated.', icon: 'success', timer: 1500, showConfirmButton: false })
                .then(() => this.router.navigate(['/ClaimInsurance/fetch-user']));
          },
          error: (err) => {
            this.isLoading = false;
            this.serverErrorMessage = err.error?.message || 'Update failed.';
          }
        });
      }
    });
  }

  clearForm() {
    this.searchId = '';
    this.isUserFound = false;
    this.serverErrorMessage = '';
    this.user = this.getEmptyUser();
  }
}