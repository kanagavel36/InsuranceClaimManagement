package com.insuranceclaimmanagement.main.dao;

import com.insuranceclaimmanagement.main.entity.MasterClaimApprovalStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMasterClaimApprovalStatusDAO extends JpaRepository<MasterClaimApprovalStatusEntity, Integer> {
}