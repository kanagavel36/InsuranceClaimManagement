package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_policy_mapping",
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "policy_id"}))
public class UserPolicyMappingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_policy_mapping_id")
    private Integer userPolicyMappingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", nullable = false)
    private PolicyEntity policy;

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UsersEntity user;

   
    @Column(name = "policy_taken_date", nullable = false)
    private LocalDate policyTakenDate;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    // Getters & Setters
    public Integer getUserPolicyMappingId() {
        return userPolicyMappingId;
    }

    public void setUserPolicyMappingId(Integer userPolicyMappingId) {
        this.userPolicyMappingId = userPolicyMappingId;
    }

    public PolicyEntity getPolicy() {
        return policy;
    }

    public void setPolicy(PolicyEntity policy) {
        this.policy = policy;
    }

    public UsersEntity getUser() {
        return user;
    }

    public void setUser(UsersEntity user) {
        this.user = user;
    }

    public LocalDate getPolicyTakenDate() {
        return policyTakenDate;
    }

    public void setPolicyTakenDate(LocalDate policyTakenDate) {
        this.policyTakenDate = policyTakenDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "UserPolicyMappingEntity{" +
                "userPolicyMappingId=" + userPolicyMappingId +
                ", policy=" + (policy != null ? policy.getPolicyId() : null) +
                ", user=" + (user != null ? user.getUserId() : null) +
                ", policyTakenDate=" + policyTakenDate +
                ", isActive=" + isActive +
                '}';
    }
}