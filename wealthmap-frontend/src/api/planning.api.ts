import api from './axios';

export interface EmergencyFundRequest {
  monthlyExpense: number;
  targetMonths: number;
}

export interface EmergencyFundResponse {
  id?: number;
  monthlyExpense: number;
  targetMonths: number;
  targetCorpus: number;
  currentLiquidAssets: number;
  progressPercentage: number;
}

export interface SipTrackerRequest {
  mutualFundAssetId?: number;
  fundName: string;
  plannedMonthlySip: number;
  sipDayOfMonth?: number;
  active?: boolean;
}

export interface SipTrackerResponse {
  id: number;
  mutualFundAssetId?: number;
  fundName: string;
  plannedMonthlySip: number;
  sipDayOfMonth: number;
  active: boolean;
}

export interface RetirementRequest {
  currentAge: number;
  retirementAge: number;
  desiredMonthlyExpenseToday: number;
  expectedReturnRate: number;
  inflationRate: number;
}

export interface RetirementResponse {
  yearsToRetirement: number;
  inflationAdjustedMonthlyExpense: number;
  requiredRetirementCorpus: number;
  projectedNetWorthAtRetirement: number;
  shortfallOrSurplus: number;
  readinessPercentage: number;
}

export const getEmergencyFund = async (): Promise<EmergencyFundResponse> => {
  const { data } = await api.get('/planning/emergency-fund');
  return data;
};

export const saveEmergencyFund = async (payload: EmergencyFundRequest): Promise<EmergencyFundResponse> => {
  const { data } = await api.post('/planning/emergency-fund', payload);
  return data;
};

export const getAllSips = async (): Promise<SipTrackerResponse[]> => {
  const { data } = await api.get('/planning/sips');
  return data;
};

export const addSip = async (payload: SipTrackerRequest): Promise<SipTrackerResponse> => {
  const { data } = await api.post('/planning/sips', payload);
  return data;
};

export const deleteSip = async (id: number): Promise<void> => {
  await api.delete(`/planning/sips/${id}`);
};

export const calculateRetirement = async (payload: RetirementRequest): Promise<RetirementResponse> => {
  const { data } = await api.post('/planning/retirement', payload);
  return data;
};
