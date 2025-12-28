package com.insuranceclaimmanagement.main.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.PolicyEntity;

@Repository
public interface IPolicyDAO extends JpaRepository<PolicyEntity, Integer> {

    @Query(name = "PolicyEntity.findActivePolicies")
    List<PolicyEntity> findActivePolicies();

    Optional<PolicyEntity> findByPolicyName(String policyName);

    @Query("SELECT p FROM PolicyEntity p ORDER BY p.coverageAmount DESC")
    List<PolicyEntity> findPolicyWithHighestCoverage();	

    @Query("SELECT p FROM PolicyEntity p WHERE p.coverageAmount > :amount ORDER BY p.coverageAmount DESC")
    List<PolicyEntity> findPoliciesWithCoverageGreaterThan(@Param("amount") Double amount);

    @Query("SELECT MIN(p.coverageAmount), MAX(p.coverageAmount), AVG(p.coverageAmount), SUM(p.coverageAmount), COUNT(p) FROM PolicyEntity p")
    List<Object[]> getOverallCoverageStatistics();

    @Query("SELECT p.isActive, COUNT(p) as policyCount FROM PolicyEntity p GROUP BY p.isActive ORDER BY policyCount DESC")
    List<Object[]> getPolicyCountByActiveStatus();

    @Query("SELECT UPPER(p.policyName) as upperName, p.policyId, p.coverageAmount FROM PolicyEntity p")
    List<Object[]> getPolicyNamesUppercase();

    @Query("SELECT p.policyId AS policyId, p.policyName AS policyName, p.coverageAmount AS coverageAmount FROM PolicyEntity p")
    List<IPolicySummaryProjection> findAllPolicySummaries();
}