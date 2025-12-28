export interface UserPolicyMapping {
  userPolicyMappingId?: number;
  userId: number;
  policyId: number;
  policyTakenDate: string;
  isActive: boolean;
    userName?: string;
    policyName?: string;
}
export interface UserBrief { userId: number; fullName: string; }
export interface PolicyBrief { policyId: number; policyName: string; }
