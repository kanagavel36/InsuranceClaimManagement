package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "user_details")
public class UserDetailsEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_details_id")
	private Integer userDetailsId;

	@NotNull
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	@JsonBackReference
	private UsersEntity user;

	@NotBlank
	@Column(name = "full_name", nullable = false, length = 100)
	private String fullName;

	@NotBlank
	@Column(name = "mobile_number", nullable = false, unique = true, length = 15)
	private String mobileNumber;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gender_id")
	private MasterGenderEntity gender;

	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "country_id")
	private MasterCountryEntity country;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "state_id")
	private MasterStateEntity state;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "city_id")
	private MasterCityEntity city;

	@Column(name = "address_line", length = 255)
	private String addressLine;

	@Column(name = "pan_number", unique = true, length = 10)
	private String panNumber;

	@Column(name = "aadhaar_number", unique = true, length = 12)
	private String aadhaarNumber;

	@Column(name = "bank_account_number", length = 20)
	private String bankAccountNumber;

	@Column(name = "profile_image_url", columnDefinition = "TEXT")
	private String profileImageUrl;

	// Getters & Setters
	public Integer getUserDetailsId() {
		return userDetailsId;
	}

	public void setUserDetailsId(Integer userDetailsId) {
		this.userDetailsId = userDetailsId;
	}

	public UsersEntity getUser() {
		return user;
	}

	public void setUser(UsersEntity user) {
		this.user = user;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public MasterGenderEntity getGender() {
		return gender;
	}

	public void setGender(MasterGenderEntity gender) {
		this.gender = gender;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public MasterCountryEntity getCountry() {
		return country;
	}

	public void setCountry(MasterCountryEntity country) {
		this.country = country;
	}

	public MasterStateEntity getState() {
		return state;
	}

	public void setState(MasterStateEntity state) {
		this.state = state;
	}

	public MasterCityEntity getCity() {
		return city;
	}

	public void setCity(MasterCityEntity city) {
		this.city = city;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	public String getProfileImageUrl() {
		return profileImageUrl;
	}

	public void setProfileImageUrl(String profileImageUrl) {
		this.profileImageUrl = profileImageUrl;
	}

	@Override
	public String toString() {
		return "UserDetailsEntity{" + "userDetailsId=" + userDetailsId + ", user="
				+ (user != null ? user.getUserId() : null) + ", fullName='" + fullName + '\'' + ", mobileNumber='"
				+ mobileNumber + '\'' + ", gender=" + (gender != null ? gender.getGenderId() : null) + ", dateOfBirth="
				+ dateOfBirth + ", country=" + (country != null ? country.getCountryId() : null) + ", state="
				+ (state != null ? state.getStateId() : null) + ", city=" + (city != null ? city.getCityId() : null)
				+ ", panNumber='" + panNumber + '\'' + '}';
	}
}