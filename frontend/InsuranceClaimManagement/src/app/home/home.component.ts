import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { forkJoin } from 'rxjs';
import Swal from 'sweetalert2';
import { PolicyService } from '../Policy.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule],
})
export class HomeComponent implements OnInit {
  userId: number = 0;
  userType: number = 0;
  userName: string = '';
  isLoading: boolean = false;
  today: Date = new Date();
  myMappedPolicies: any[] = [];
  eligibleForClaim: any[] = [];
  userClaimHistory: any[] = [];
  workQueue: any[] = [];
  allSystemRecords: any[] = [];

  // --- Pagination ---
  pageSize: number = 5;
  currentPageHistory: number = 1;
  paginatedHistory: any[] = [];
  currentPageQueue: number = 1;
  paginatedQueue: any[] = [];
  currentPageRecords: number = 1;
  paginatedRecords: any[] = [];

  selectedItem: any | null = null;
  showClaimModal: boolean = false;
  showProcessModal: boolean = false;
  showViewModal: boolean = false;
  //file
  selectedProofFile: File | null = null;
  claimReq = { claimedAmount: null, message: '', proofUrl: '' };
  processForm = { statusId: 1, paymentVerified: false, amount: 0, remarks: '' };

  constructor(private service: PolicyService) { }

  ngOnInit() {
    const rawId = localStorage.getItem('userId') || '0';
    this.userId = parseInt(rawId.toString().split(':')[0]);
    this.userType = Number(localStorage.getItem('userType'));
    this.userName = localStorage.getItem('userName') || 'User';
    this.loadDashboard();
  }

  loadDashboard() {
    this.isLoading = true;
    if (this.userType === 3) {
      this.loadCustomerDashboard();
    } else {
      this.loadStaffOrAdminDashboard();
    }
  }

  loadCustomerDashboard() {
    forkJoin({
      mappings: this.service.listUserPolicyMappings(),
      policies: this.service.fetchPolicy(),
      myClaims: this.service.getClaimsByUserId(this.userId),
    }).subscribe({
      next: (res) => {
        const myMaps = (res.mappings || []).filter((m: any) => m.userId == this.userId);
        this.myMappedPolicies = myMaps.map((m: any) => {
          const p = res.policies.find((pol: any) => pol.policyId == m.policyId);
          const elig = this.checkEligibility(
            m.policyTakenDate,
            p?.claimActivationPeriodMonths || 0
          );
          return { ...m, ...p, ...elig };
        });
        this.eligibleForClaim = this.myMappedPolicies.filter((p) => p.isEligible);
        this.userClaimHistory = res.myClaims;
        this.updatePagination('history');
        this.isLoading = false;
      },
      error: () => (this.isLoading = false),
    });
  }

  loadStaffOrAdminDashboard() {
    const pendingStatus = this.userType === 1 ? 2 : 1;
    forkJoin({
      pending: this.service.getClaimsByStatus(pendingStatus),
      all: this.service.getAllClaims(),
    }).subscribe({
      next: (res) => {
        this.workQueue = res.pending;
        this.allSystemRecords = res.all;
        this.updatePagination('queue');
        this.updatePagination('records');
        this.isLoading = false;
      },
      error: () => (this.isLoading = false),
    });
  }

  onFileSelected(event: any) {
    this.selectedProofFile = event.target.files[0];
  }

  submitClaim(form: NgForm) {
    if (form.invalid || !this.selectedProofFile) {
      Swal.fire('Error', 'Please fill all fields and upload proof', 'error');
      return;
    }

    this.isLoading = true;

    this.service.uploadClaimProof(this.selectedProofFile).subscribe({
      next: (res: any) => {
        const payload = {
          userId: this.userId,
          policyId: this.selectedItem.policyId,
          claimedAmount: this.claimReq.claimedAmount,
          claimMessage: this.claimReq.message,
          proofDocumentUrl: res.fileName,
        };

        this.service.addClaimRequest(payload).subscribe({
          next: () => {
            this.notifySuccess('Claim Submitted Successfully with Proof');
            this.showClaimModal = false;
            this.selectedProofFile = null;
            this.loadDashboard();
          },
          error: () => {
            this.isLoading = false;
          },
        });
      },
      error: () => {
        this.isLoading = false;
        Swal.fire('Error', 'File upload failed', 'error');
      },
    });
  }
  confirmProcess(form: NgForm) {
    if (form.invalid) return;
    if (this.userType === 2) {
      this.service
        .verifyClaim(
          this.selectedItem.claimId,
          this.processForm.paymentVerified,
          this.processForm.statusId,
          this.processForm.remarks,
          this.userId
        )
        .subscribe(() => this.notifySuccess('Verified Successfully'));
    } else {
      this.service
        .approveClaim(
          this.selectedItem.claimId,
          this.processForm.amount,
          this.processForm.statusId,
          this.processForm.remarks,
          this.userId
        )
        .subscribe(() => {
          if (this.processForm.statusId == 3) {
            this.renewMappingDate();
          } else {
            this.notifySuccess('Action Processed');
          }
        });
    }
  }

  renewMappingDate() {
    this.service.listUserPolicyMappings().subscribe((maps) => {
      const target = maps.find(
        (m) => m.userId == this.selectedItem.userId && m.policyId == this.selectedItem.policyId
      );
      if (target) {
        target.policyTakenDate = new Date().toISOString().split('T')[0];
        this.service
          .updateUserPolicyMapping(target)
          .subscribe(() => this.notifySuccess('Approved & Policy Renewed'));
      }
    });
  }
  updatePagination(type: string) {
    if (type === 'history') {
      const start = (this.currentPageHistory - 1) * this.pageSize;
      this.paginatedHistory = this.userClaimHistory.slice(start, start + this.pageSize);
    } else if (type === 'queue') {
      const start = (this.currentPageQueue - 1) * this.pageSize;
      this.paginatedQueue = this.workQueue.slice(start, start + this.pageSize);
    } else if (type === 'records') {
      const start = (this.currentPageRecords - 1) * this.pageSize;
      this.paginatedRecords = this.allSystemRecords.slice(start, start + this.pageSize);
    }
  }

  getPages(list: any[]): number[] {
    const total = Math.ceil((list?.length || 0) / this.pageSize);
    return Array.from({ length: total }, (_, i) => i + 1);
  }

  goToPage(type: string, page: number) {
    if (type === 'history') this.currentPageHistory = page;
    else if (type === 'queue') this.currentPageQueue = page;
    else if (type === 'records') this.currentPageRecords = page;
    this.updatePagination(type);
  }

  checkEligibility(takenDate: string, wait: number) {
    const d1 = new Date(takenDate);
    const d2 = new Date();
    const months = (d2.getFullYear() - d1.getFullYear()) * 12 + (d2.getMonth() - d1.getMonth());
    return { isEligible: months >= wait };
  }

  openClaimRequest(policy: any) {
    this.selectedItem = policy;
    this.claimReq = { claimedAmount: null, message: '', proofUrl: '' };
    this.selectedProofFile = null;
    this.showClaimModal = true;
  }

  openProcess(claim: any) {
    this.selectedItem = claim;
    this.processForm = {
      statusId: 1,
      paymentVerified: claim.paymentVerification,
      amount: claim.claimedAmount,
      remarks: '',
    };
    this.showProcessModal = true;
  }

  openView(claim: any) {
    this.selectedItem = claim;
    this.showViewModal = true;
  }

  notifySuccess(msg: string) {
    Swal.fire({
      title: 'Done!',
      text: msg,
      icon: 'success',
      timer: 1500,
      showConfirmButton: false,
    });
    this.showProcessModal = false;
    this.loadDashboard();
  }

  getTotalPayout() {
    return this.userClaimHistory
      .filter((c) => c.approvalStatusId === 3)
      .reduce((s, c) => s + (c.finalAmount || 0), 0);
  }
}
