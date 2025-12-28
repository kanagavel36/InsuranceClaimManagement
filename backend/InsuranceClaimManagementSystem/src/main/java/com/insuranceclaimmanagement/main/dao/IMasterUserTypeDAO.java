package com.insuranceclaimmanagement.main.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.MasterUserTypeEntity;

@Repository
public interface IMasterUserTypeDAO extends JpaRepository<MasterUserTypeEntity, Integer> {
}