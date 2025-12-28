package com.insuranceclaimmanagement.main.dao;

import com.insuranceclaimmanagement.main.entity.RequestedClaimEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IRequestedClaimDAO extends JpaRepository<RequestedClaimEntity, Integer> {
    List<RequestedClaimEntity> findByUser_UserId(Integer userId);
    List<RequestedClaimEntity> findByApprovalStatus_ApprovalStatusId(Integer statusId);
}