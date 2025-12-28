import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { forkJoin } from 'rxjs';
import { PolicyService } from '../Policy.service';

@Component({
  selector: 'app-fetch-mapping',
  templateUrl: './FetchMapping.component.html',
  styleUrls: ['./FetchMapping.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class FetchMappingComponent implements OnInit {

  mappings: any[] = [];          
  enrichedMappings: any[] = [];  
  filteredMappings: any[] = [];  
  paginatedMappings: any[] = []; 

  userType: number = 0; 

  userNameFilter: string = '';
  policyNameFilter: string = '';
  statusFilter: string = '';
  
  isLoading: boolean = false;
  
  currentPage: number = 1;
  pageSize: number = 10;
  totalPages: number = 1;
  sortColumn: string = 'userPolicyMappingId';
  sortDirection: 'asc' | 'desc' = 'asc';

  constructor(private service: PolicyService, private router: Router) { }

  ngOnInit() {
    const storedType = localStorage.getItem('userType');
    this.userType = storedType ? parseInt(storedType) : 0;
    this.loadInitialData();
  }

  loadInitialData() {
    this.isLoading = true;
    forkJoin({
      users: this.service.getAllUsersWithDetails(),
      policies: this.service.fetchPolicy()
    }).subscribe({
      next: (response) => {
        const userList = response.users || [];
        const policyList = response.policies || [];

        this.service.listUserPolicyMappings().subscribe({
          next: (mappingData) => {
            this.enrichedMappings = (mappingData || []).map(m => {
              const userObj = userList.find((u: any) => String(u.userId) === String(m.userId));
              const policyObj = policyList.find((p: any) => String(p.policyId) === String(m.policyId));
              return {
                ...m,
                userName: userObj ? (userObj.userDetails?.fullName || userObj.userEmail) : 'Unknown User',
                policyName: policyObj ? policyObj.policyName : 'Unknown Policy'
              };
            });
            this.mappings = [...this.enrichedMappings];
            this.applyFilters();
            this.isLoading = false;
          },
          error: () => this.isLoading = false
        });
      },
      error: () => this.isLoading = false
    });
  }

  applyFilters() {
    let result = [...this.enrichedMappings];
    if (this.userNameFilter.trim()) {
      result = result.filter(m => m.userName.toLowerCase().includes(this.userNameFilter.toLowerCase()));
    }
    if (this.policyNameFilter.trim()) {
      result = result.filter(m => m.policyName.toLowerCase().includes(this.policyNameFilter.toLowerCase()));
    }
    if (this.statusFilter) {
      result = result.filter(m => m.isActive === (this.statusFilter === 'active'));
    }
    this.filteredMappings = result;
    this.sortData();
    this.updatePagination();
  }

  onUpdate(id: number) {
    this.router.navigate(['/ClaimInsurance/update-Mapping'], { queryParams: { id: id } });
  }

  updatePagination() {
    this.totalPages = Math.ceil(this.filteredMappings.length / this.pageSize) || 1;
    const start = (this.currentPage - 1) * this.pageSize;
    this.paginatedMappings = this.filteredMappings.slice(start, start + this.pageSize);
  }

  getPages() { return Array.from({ length: this.totalPages }, (_, i) => i + 1); }
  goToPage(p: number) { this.currentPage = p; this.updatePagination(); }
  previousPage() { if (this.currentPage > 1) { this.currentPage--; this.updatePagination(); } }
  nextPage() { if (this.currentPage < this.totalPages) { this.currentPage++; this.updatePagination(); } }

  sortBy(column: string) {
    this.sortDirection = (this.sortColumn === column && this.sortDirection === 'asc') ? 'desc' : 'asc';
    this.sortColumn = column;
    this.sortData();
    this.updatePagination();
  }

  sortData() {
    this.filteredMappings.sort((a, b) => {
      let v1 = a[this.sortColumn], v2 = b[this.sortColumn];
      return this.sortDirection === 'asc' ? (v1 > v2 ? 1 : -1) : (v1 < v2 ? 1 : -1);
    });
  }

  clearFilters() {
    this.userNameFilter = ''; this.policyNameFilter = ''; this.statusFilter = '';
    this.applyFilters();
  }
}