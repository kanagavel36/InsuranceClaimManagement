export interface Policy {
  policyId?: number;
  policyName: string;
  coverageAmount: number;
  monthlyPayableAmount: number;
  claimActivationPeriodMonths: number;
  policyDescription?: string;
  isActive: boolean;
}
 