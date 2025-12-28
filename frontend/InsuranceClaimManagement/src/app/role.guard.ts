import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

export const roleGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  
  const userType = localStorage.getItem('userType');
  const isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';

  if (!isLoggedIn) {
    router.navigate(['/login']);
    return false;
  }

  const expectedRoles: number[] = route.data['expectedRoles'];

  if (userType && expectedRoles.includes(Number(userType))) {
    return true;
  } else {
    router.navigate(['/ClaimInsurance/home']);
    return false;
  }
};