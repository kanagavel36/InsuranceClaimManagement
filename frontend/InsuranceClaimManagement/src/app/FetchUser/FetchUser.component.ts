import { Component, OnInit } from '@angular/core';
import { PolicyService } from '../Policy.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { User } from '../Model/User';

@Component({
  selector: 'app-FetchUser',
  templateUrl: './FetchUser.component.html',
  styleUrls: ['./FetchUser.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule],
})
export class FetchUserComponent implements OnInit {
  users: User[] = [];
  filteredUsers: User[] = [];
  paginatedUsers: User[] = [];

  userType: number = 0;

  userTypeMap = new Map<number, string>();
  genderMap = new Map<number, string>();
  countryMap = new Map<number, string>();
  stateName: string = '';
  cityName: string = '';

  userIdFilter: string = '';
  userNameFilter: string = '';
  statusFilter: string = 'active';

  selectedUser: User | null = null;

  sortColumn: string = 'userId';
  sortDirection: 'asc' | 'desc' = 'asc';
  currentPage: number = 1;
  pageSize: number = 10;
  totalPages: number = 1;
  isLoading: boolean = false;

  constructor(private policyService: PolicyService, private router: Router) {}

  ngOnInit() {
    const storedType = localStorage.getItem('userType');
    this.userType = storedType ? parseInt(storedType) : 0;

    this.loadMasterData();
    this.loadUsers();
  }

  loadMasterData() {
    this.policyService
      .fetchUserTypes()
      .subscribe((data) => data.forEach((t) => this.userTypeMap.set(t.userTypeId, t.userTypeName)));
    this.policyService
      .fetchGenders()
      .subscribe((data) => data.forEach((g) => this.genderMap.set(g.genderId, g.genderName)));
    this.policyService
      .fetchCountries()
      .subscribe((data) => data.forEach((c) => this.countryMap.set(c.countryId, c.countryName)));
  }

  loadUsers() {
    this.isLoading = true;
    this.policyService.getAllUsersWithDetails().subscribe({
      next: (data) => {
        this.users = data;
        this.applyFilters();
        this.isLoading = false;
      },
      error: () => (this.isLoading = false),
    });
  }

  applyFilters() {
    let result = [...this.users];
    if (this.userType === 2) {
      result = result.filter((u) => u.userTypeId === 3);
    }
    if (this.userIdFilter)
      result = result.filter((u) => u.userId?.toString().includes(this.userIdFilter.trim()));
    if (this.userNameFilter)
      result = result.filter((u) =>
        u.userDetails?.fullName.toLowerCase().includes(this.userNameFilter.toLowerCase().trim())
      );
    if (this.statusFilter)
      result = result.filter((u) => u.isActive === (this.statusFilter === 'active'));

    this.filteredUsers = result;
    this.sortData();
    this.updatePagination();
  }

  viewDetails(user: User) {
    this.selectedUser = user;
    this.stateName = '...';
    this.cityName = '...';
    if (user.userDetails) {
      this.policyService.fetchStatesByCountry(user.userDetails.countryId).subscribe((states) => {
        const s = states.find((st) => st.stateId === user.userDetails?.stateId);
        this.stateName = s ? s.stateName : 'N/A';
      });
      this.policyService.fetchCitiesByState(user.userDetails.stateId).subscribe((cities) => {
        const c = cities.find((ct) => ct.cityId === user.userDetails?.cityId);
        this.cityName = c ? c.cityName : 'N/A';
      });
    }
  }

  editUser(id: any) {
    this.router.navigate(['/ClaimInsurance/update-user'], { queryParams: { id } });
  }
  closeDetails() {
    this.selectedUser = null;
  }

  updatePagination() {
    this.totalPages = Math.ceil(this.filteredUsers.length / this.pageSize) || 1;
    const start = (this.currentPage - 1) * this.pageSize;
    this.paginatedUsers = this.filteredUsers.slice(start, start + this.pageSize);
  }

  getPages() {
    return Array.from({ length: this.totalPages }, (_, i) => i + 1);
  }
  goToPage(p: number) {
    this.currentPage = p;
    this.updatePagination();
  }

  sortBy(col: string) {
    this.sortDirection = this.sortColumn === col && this.sortDirection === 'asc' ? 'desc' : 'asc';
    this.sortColumn = col;
    this.sortData();
    this.updatePagination();
  }

  sortData() {
    this.filteredUsers.sort((a: any, b: any) => {
      let v1 = this.sortColumn === 'fullName' ? a.userDetails?.fullName : a[this.sortColumn];
      let v2 = this.sortColumn === 'fullName' ? b.userDetails?.fullName : b[this.sortColumn];
      return this.sortDirection === 'asc' ? (v1 > v2 ? 1 : -1) : v1 < v2 ? 1 : -1;
    });
  }

  clearFilters() {
    this.userIdFilter = '';
    this.userNameFilter = '';
    this.statusFilter = '';
    this.applyFilters();
  }
}
