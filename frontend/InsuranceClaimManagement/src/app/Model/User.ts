export interface MasterUserType {
    userTypeId: number;
    userTypeName: string;
}

export interface MasterGender {
    genderId: number;
    genderName: string;
}


export interface MasterCountry {
    countryId: number;
    countryName: string;
}


export interface MasterState {
    stateId: number;
    stateName: string;
    countryId: number;
}


export interface MasterCity {
    cityId: number;
    cityName: string;
    stateId: number;
}


export interface UserDetails {
    userDetailsId?: number;
    userId?: number;
    fullName: string;
    mobileNumber: string;
    genderId: number;
    dateOfBirth: Date | string;
    countryId: number;
    stateId: number;
    cityId: number;
    addressLine: string;
    panNumber: string;
    aadhaarNumber: string;
    bankAccountNumber: string;
    profileImageUrl?: string;
}


export interface User {
    userId?: number;
    userEmail: string;
    userPassword?: string;
    userTypeId: number;
    isActive: boolean;
    createdByUserId?: number;
    createdAt?: Date | string;
    updatedByUserId?: number;
    updatedAt?: Date | string;
    userDetails?: UserDetails; 
}