export interface RequestedClaim {
  claimId?: number;
  userId: number;
  fullName?: string;
  policyId: number;
  policyName?: string;

  claimedAmount: number;    
  finalAmount?: number;      

  claimMessage: string;
  proofDocumentUrl: string;
  paymentVerification?: boolean;
  approvalStatusId?: number;
  statusName?: string; 
  requestedAt?: string | Date;


  verifiedByUserId?: number;
  verifiedAt?: string | Date;
  employeeRemarks?: string;

  
  approvedByUserId?: number;
  approvedAt?: string | Date;
  adminRemarks?: string;
  rejectionReason?: string;
}