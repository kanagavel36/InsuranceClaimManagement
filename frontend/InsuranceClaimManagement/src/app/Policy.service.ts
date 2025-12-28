import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Policy } from './Model/Policy';
import { Injectable, NgZone } from '@angular/core';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { LoggerService } from './Logger.service';
import {
  MasterCity,
  MasterCountry,
  MasterGender,
  MasterState,
  MasterUserType,
  User,
} from './Model/User';

@Injectable({
  providedIn: 'root',
})
export class PolicyService {
  private baseUrl = 'http://localhost:8080';
  private timeoutId: any;
  private readonly IDLE_TIMEOUT = 300000;

  constructor(
    private http: HttpClient,
    private router: Router,
    private loggerService: LoggerService,
    private ngZone: NgZone
  ) {}

  // --- Session Logic ---
  resetIdleTimer() {
    if (this.timeoutId) clearTimeout(this.timeoutId);
    if (this.isLoggedIn()) {
      this.ngZone.runOutsideAngular(() => {
        this.timeoutId = setTimeout(() => {
          this.ngZone.run(() => this.handleAutoLogout());
        }, this.IDLE_TIMEOUT);
      });
    }
  }

  handleAutoLogout() {
    this.logout(true);
    Swal.fire({
      icon: 'info',
      title: 'Session Expired',
      text: 'You have been logged out automatically due to inactivity.',
      timer: 5000,
      timerProgressBar: true,
      confirmButtonColor: '#1E3A8A',
    });
  }

  logout(isAutoLogout: boolean = false) {
    const email = this.getUserEmail();
    if (email) this.loggerService.logLogout(email);
    localStorage.clear();
    if (this.timeoutId) clearTimeout(this.timeoutId);
    this.router.navigate(['']);
  }

  isLoggedIn(): boolean {
    return localStorage.getItem('isLoggedIn') === 'true';
  }
  getUserEmail(): string | null {
    return localStorage.getItem('userEmail');
  }
  setLoginTime() {
    localStorage.setItem('loginTime', new Date().toLocaleString());
    this.resetIdleTimer();
  }
  getLoginTime(): string | null {
    return localStorage.getItem('loginTime');
  }

  // --- Policy API ---
  fetchPolicy(): Observable<Policy[]> {
    return this.http.get<Policy[]>(`${this.baseUrl}/policy/list`);
  }
  addPolicy(policy: Policy): Observable<Policy> {
    return this.http.post<Policy>(`${this.baseUrl}/policy/add`, policy);
  }
  updatePolicy(policy: Policy): Observable<Policy> {
    return this.http.post<Policy>(`${this.baseUrl}/policy/update`, policy);
  }
  fetchPolicyById(id: any): Observable<Policy> {
    return this.http.get<Policy>(`${this.baseUrl}/policy/findById/${id}`);
  }
  fetchAllActivePolicies(): Observable<Policy[]> {
    return this.http.get<Policy[]>(`${this.baseUrl}/policy/listActive`);
  }

  // --- User API ---
  addUser(user: User): Observable<User> {
    return this.http.post<User>(`${this.baseUrl}/user/addUser`, user);
  }
  updateUser(user: User): Observable<User> {
    return this.http.put<User>(`${this.baseUrl}/user/updateUser`, user);
  }
  getAllUsersWithDetails(): Observable<User[]> {
    return this.http.get<User[]>(`${this.baseUrl}/user/allWithDetails`);
  }
  getUserWithDetails(userId: number): Observable<User> {
    return this.http.get<User>(`${this.baseUrl}/user/withDetails?userId=${userId}`);
  }

  // --- Mapping API ---
  addUserPolicyMapping(dto: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/userpolicy/add`, dto);
  }
  updateUserPolicyMapping(dto: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/userpolicy/update`, dto);
  }
  listUserPolicyMappings(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/userpolicy/list`);
  }
  findUserPolicyMappingById(id: any): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/userpolicy/findById/${id}`);
  }
  getFullSystemReport(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/userpolicy/full-system-report`);
  }

  fetchUserTypes(): Observable<MasterUserType[]> {
    return this.http.get<MasterUserType[]>(`${this.baseUrl}/master/userTypes`);
  }
  fetchGenders(): Observable<MasterGender[]> {
    return this.http.get<MasterGender[]>(`${this.baseUrl}/master/genders`);
  }
  fetchCountries(): Observable<MasterCountry[]> {
    return this.http.get<MasterCountry[]>(`${this.baseUrl}/master/countries`);
  }
  fetchStatesByCountry(id: number): Observable<MasterState[]> {
    return this.http.get<MasterState[]>(`${this.baseUrl}/master/states/${id}`);
  }
  fetchCitiesByState(id: number): Observable<MasterCity[]> {
    return this.http.get<MasterCity[]>(`${this.baseUrl}/master/cities/${id}`);
  }

  addClaimRequest(claimData: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/requestedclaim/submit`, claimData);
  }

  verifyClaim(
    claimId: number,
    paymentStatus: boolean,
    statusId: number,
    remarks: string,
    employeeId: number
  ): Observable<any> {
    const params = new HttpParams()
      .set('paymentStatus', paymentStatus.toString())
      .set('statusId', statusId.toString())
      .set('remarks', remarks)
      .set('employeeId', employeeId.toString());

    return this.http.put<any>(`${this.baseUrl}/requestedclaim/verify/${claimId}`, {}, { params });
  }

  approveClaim(
    claimId: number,
    amount: number,
    statusId: number,
    remarks: string,
    adminId: number
  ): Observable<any> {
    const params = new HttpParams()
      .set('amount', amount.toString())
      .set('statusId', statusId.toString())
      .set('remarks', remarks)
      .set('adminId', adminId.toString());

    return this.http.put<any>(`${this.baseUrl}/requestedclaim/approve/${claimId}`, {}, { params });
  }
  uploadProfileImage(file: File, userId: number): Observable<any> {
    const formData = new FormData();
    formData.append('file', file);
    formData.append('userId', userId.toString());
    return this.http.post(`${this.baseUrl}/user/uploadProfile`, formData);
  }
  uploadClaimProof(file: File): Observable<any> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post(`${this.baseUrl}/requestedclaim/uploadProof`, formData);
  }
  // 4. Fetch Methods
  getClaimsByUserId(userId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/requestedclaim/listByUser/${userId}`);
  }
  getClaimsByStatus(statusId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/requestedclaim/listByStatus/${statusId}`);
  }
  getAllClaims(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/requestedclaim/listAll`);
  }
}
