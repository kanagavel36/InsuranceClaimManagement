import { Routes } from '@angular/router';
import { PageNotFoundComponent } from './PageNotFound/PageNotFound.component';
import { DashboardComponent } from './Dashboard/Dashboard.component';
import { AddPolicyComponent } from './AddPolicy/AddPolicy.component';
import { FetchPolicyComponent } from './FetchPolicy/FetchPolicy.component';
import { LoginComponent } from './Login/Login.component';
import { HomeComponent } from './home/home.component';
import { AboutComponent } from './about/about.component';
import { UpdatePolicyComponent } from './UpdatePolicy/UpdatePolicy.component';
import { AddUserComponent } from './AddUser/AddUser.component';
import { FetchUserComponent } from './FetchUser/FetchUser.component';
import { UpdateUserComponent } from './UpdateUser/UpdateUser.component';
import { AddMappingComponent } from './AddMapping/AddMapping.component';
import { UpdateMappingComponent } from './UpdateMapping/UpdateMapping.component';
import { FetchMappingComponent } from './FetchMapping/FetchMapping.component';
import { roleGuard } from './role.guard';

export const routes: Routes = [
  // Auth
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },

  {
    path: 'ClaimInsurance',
    component: DashboardComponent,
    children: [
      // General
      { path: 'home', component: HomeComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2, 3] } },
      { path: 'about', component: AboutComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2, 3] } },

      // Policy
      { path: 'add-policy', component: AddPolicyComponent, canActivate: [roleGuard], data: { expectedRoles: [1] } },
      { path: 'update-policy', component: UpdatePolicyComponent, canActivate: [roleGuard], data: { expectedRoles: [1] } },
      { path: 'fetch-policy', component: FetchPolicyComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2, 3] } },

      // User
      { path: 'add-user', component: AddUserComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },
      { path: 'update-user', component: UpdateUserComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },
      { path: 'fetch-user', component: FetchUserComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },

      // Mapping
      { path: 'add-Mapping', component: AddMappingComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },
      { path: 'update-Mapping', component: UpdateMappingComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },
      { path: 'fetch-Mapping', component: FetchMappingComponent, canActivate: [roleGuard], data: { expectedRoles: [1, 2] } },

      { path: '', redirectTo: 'home', pathMatch: 'full' },
    ],
  },

  // Error
  { path: '**', component: PageNotFoundComponent },
];