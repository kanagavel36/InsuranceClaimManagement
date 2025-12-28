export interface UserPolicyDetails {
  userId: number;
  userEmail: string;
  userPassword:string;
  userIsActive: boolean;
  createdAt: string;     
  updatedAt: string;     

  userTypeName: string;

  fullName: string;
  mobileNumber: string;
  dateOfBirth: string;  
  addressLine: string;
  panNumber: string;
  aadhaarNumber: string;
  bankAccountNumber: string;
  profileImageUrl: string;

  genderName: string;
  countryName: string;
  stateName: string;
  cityName: string;

  policyName: string;
  coverageAmount: number;          
  monthlyPayableAmount: number;   
  claimActivationPeriodMonths: number;
  policyDescription: string;

  policyTakenDate: string;        
  policyIsActive: boolean;
}
