import { Component, OnInit } from '@angular/core';
import { User, MasterUserType, MasterGender, MasterCountry, MasterState, MasterCity } from '../Model/User';
import { PolicyService } from '../Policy.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';

@Component({
  selector: 'app-AddUser',
  templateUrl: './AddUser.component.html',
  styleUrls: ['./AddUser.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class AddUserComponent implements OnInit {

  allUserTypes: MasterUserType[] = [];
  availableUserTypes: MasterUserType[] = [];
  
  genders: MasterGender[] = [];
  countries: MasterCountry[] = [];
  states: MasterState[] = [];
  cities: MasterCity[] = [];
  
  serverErrorMessage: string = '';
  isLoading: boolean = false;
  isRoleVisible: boolean = true; 

  user: User = {
    userEmail: '', userPassword: '', userTypeId: 0, isActive: true,
    createdByUserId: 0,
    userDetails: {
      fullName: '', mobileNumber: '', genderId: 0, dateOfBirth: '',
      countryId: 0, stateId: 0, cityId: 0, addressLine: '',
      panNumber: '', aadhaarNumber: '', bankAccountNumber: '', profileImageUrl: ''
    }
  };

  constructor(private service: PolicyService, private router: Router) { }

  ngOnInit() {
    this.loadInitialMasterData();
  }

  loadInitialMasterData() {
    this.service.fetchUserTypes().subscribe({
      next: (data) => {
        this.allUserTypes = data;
        this.checkUserAccess(); 
      },
      error: (err) => console.error('Error fetching user types', err)
    });

    this.service.fetchGenders().subscribe(data => this.genders = data);
    this.service.fetchCountries().subscribe(data => this.countries = data);
  }

  checkUserAccess() {
    const loggedInType = Number(localStorage.getItem('userType'));
    
    if (loggedInType === 1) { 
      this.isRoleVisible = true;
      this.availableUserTypes = this.allUserTypes;
    } else if (loggedInType === 2) { 
      this.isRoleVisible = false;
      this.availableUserTypes = this.allUserTypes.filter(t => t.userTypeId === 3);
      this.user.userTypeId = 3; 
    }
  }


  onCountryChange() {
    const countryId = this.user.userDetails?.countryId;
    if (countryId) {
      this.service.fetchStatesByCountry(countryId).subscribe(data => {
        this.states = data;
        this.cities = [];
        this.user.userDetails!.stateId = 0;
        this.user.userDetails!.cityId = 0;
      });
    }
  }

  onStateChange() {
    const stateId = this.user.userDetails?.stateId;
    if (stateId) {
      this.service.fetchCitiesByState(stateId).subscribe(data => {
        this.cities = data;
        this.user.userDetails!.cityId = 0;
      });
    }
  }

  onSubmit(form: NgForm) {
    this.serverErrorMessage = '';
    if (form.invalid) return;

    const currentId = localStorage.getItem('userId');
    if (currentId) this.user.createdByUserId = Number(currentId);

    this.isLoading = true;
    this.service.addUser(this.user).subscribe({
      next: () => {
        this.isLoading = false;
        Swal.fire({ title: 'Success!', text: 'User Registered.', icon: 'success', confirmButtonColor: '#193ea1' })
            .then(() => this.router.navigate(['/ClaimInsurance/fetch-user']));
      },
      error: (err) => {
        this.isLoading = false;
        this.serverErrorMessage = err.error?.message || 'Error occurred during registration.';
      }
    });
  }

  resetForm(form: NgForm) {
    form.resetForm();
    this.serverErrorMessage = '';
    this.checkUserAccess();
  }
}