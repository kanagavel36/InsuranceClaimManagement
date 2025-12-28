import { Component, OnInit } from '@angular/core';
import { Policy } from '../Model/Policy';
import { PolicyService } from '../Policy.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-FetchPolicy',
  templateUrl: './FetchPolicy.component.html',
  styleUrls: ['./FetchPolicy.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class FetchPolicyComponent implements OnInit {

  policies: Policy[] = [];
  filteredPolicies: Policy[] = [];
  paginatedPolicies: Policy[] = []; 
  
  userType: number = 0;

  // Filters
  policyIdFilter: string = '';
  policyNameFilter: string = '';
  statusFilter: string = 'active'; 
  coverageFilter: string = '';
  premiumFilter: string = '';
  
  selectedPolicy: Policy | null = null;
  
  // Sorting & Pagination
  sortColumn: string = 'policyId';
  sortDirection: 'asc' | 'desc' = 'asc';
  currentPage: number = 1;
  pageSize: number = 10;
  totalPages: number = 1;

  constructor(private policyService: PolicyService, private router: Router) { }

  ngOnInit() {
    const storedType = localStorage.getItem('userType');
    this.userType = storedType ? parseInt(storedType) : 0;
    this.loadPolicies();
  }

  loadPolicies() {
    this.policyService.fetchPolicy().subscribe({
      next: (data) => {
        this.policies = data;
        this.applyFilters();
      }
    });
  }

  applyFilters() {
    let result = [...this.policies];
    
    if (this.policyIdFilter) {
      result = result.filter(p => p.policyId?.toString().includes(this.policyIdFilter));
    }
    if (this.policyNameFilter.trim()) {
      result = result.filter(p => p.policyName?.toLowerCase().includes(this.policyNameFilter.toLowerCase()));
    }
    if (this.statusFilter) {
      result = result.filter(p => p.isActive === (this.statusFilter === 'active'));
    }
    if (this.coverageFilter) {
      result = result.filter(p => {
        const val = p.coverageAmount || 0;
        if (this.coverageFilter === '0-50000') return val <= 50000;
        if (this.coverageFilter === '500001+') return val > 500000;
        return true;
      });
    }

    this.filteredPolicies = result;
    this.currentPage = 1;
    this.updatePagination();
  }

  // --- POPUP LOGIC ---
  viewDetails(policy: Policy) { this.selectedPolicy = policy; }
  closeDetails() { this.selectedPolicy = null; }

  updatePagination() {
    this.totalPages = Math.ceil(this.filteredPolicies.length / this.pageSize);
    const start = (this.currentPage - 1) * this.pageSize;
    this.paginatedPolicies = this.filteredPolicies.slice(start, start + this.pageSize);
  }

  getPages() { return Array.from({length: this.totalPages}, (_, i) => i + 1); }
  
  goToPage(p: number) { 
    if (p >= 1 && p <= this.totalPages) {
      this.currentPage = p; 
      this.updatePagination(); 
    }
  }

  sortBy(col: string) {
    this.sortDirection = (this.sortColumn === col && this.sortDirection === 'asc') ? 'desc' : 'asc';
    this.sortColumn = col;
    this.filteredPolicies.sort((a: any, b: any) => {
      const v1 = a[col], v2 = b[col];
      return this.sortDirection === 'asc' ? (v1 > v2 ? 1 : -1) : (v1 < v2 ? 1 : -1);
    });
    this.updatePagination();
  }

  editPolicy(id: any) {
    this.router.navigate(['/ClaimInsurance/update-policy'], { queryParams: { id } });
  }

  clearFilters() {
    this.policyIdFilter = ''; this.policyNameFilter = ''; this.statusFilter = '';
    this.coverageFilter = ''; this.premiumFilter = '';
    this.applyFilters();
  }
}