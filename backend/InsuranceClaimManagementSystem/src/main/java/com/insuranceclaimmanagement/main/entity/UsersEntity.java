package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener.class)
public class UsersEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Integer userId;

	@Email
	@Column(name = "user_email", nullable = false, unique = true, length = 100)
	private String userEmail;

	@Column(name = "user_password", nullable = false, length = 255)
	private String userPassword;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_type_id")
	private MasterUserTypeEntity userType;

	@Column(name = "is_active", nullable = false)
	private Boolean isActive = true;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by_user_id")
	private UsersEntity createdByUser;

	@CreatedDate
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "updated_by_user_id")
	private UsersEntity updatedByUser;

	@LastModifiedDate
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	
	// One-to-One mapping with UserDetailsEntity
	@JsonManagedReference
	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
	private UserDetailsEntity userDetails;


	// One-to-Many mapping with UserPolicyMappingEntity
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<UserPolicyMappingEntity> userPolicyMappings = new ArrayList<>();

	// Getters & Setters
	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public MasterUserTypeEntity getUserType() {
		return userType;
	}

	public void setUserType(MasterUserTypeEntity userType) {
		this.userType = userType;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public UsersEntity getCreatedByUser() {
		return createdByUser;
	}

	public void setCreatedByUser(UsersEntity createdByUser) {
		this.createdByUser = createdByUser;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public UsersEntity getUpdatedByUser() {
		return updatedByUser;
	}

	public void setUpdatedByUser(UsersEntity updatedByUser) {
		this.updatedByUser = updatedByUser;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public UserDetailsEntity getUserDetails() {
		return userDetails;
	}

	public void setUserDetails(UserDetailsEntity userDetails) {
		this.userDetails = userDetails;
		if (userDetails != null) {
			userDetails.setUser(this); // Bidirectional sync
		}
	}



	public List<UserPolicyMappingEntity> getUserPolicyMappings() {
		return userPolicyMappings;
	}

	public void setUserPolicyMappings(List<UserPolicyMappingEntity> userPolicyMappings) {
		this.userPolicyMappings = userPolicyMappings;
	}

	@Override
	public String toString() {
		return "UsersEntity{" + "userId=" + userId + ", userEmail='" + userEmail + '\'' + ", userType="
				+ (userType != null ? userType.getUserTypeId() : null) + ", isActive=" + isActive + ", createdByUser="
				+ (createdByUser != null ? createdByUser.getUserId() : null) + ", createdAt=" + createdAt
				+ ", updatedByUser=" + (updatedByUser != null ? updatedByUser.getUserId() : null) + ", updatedAt="
				+ updatedAt + '}';
	}
}