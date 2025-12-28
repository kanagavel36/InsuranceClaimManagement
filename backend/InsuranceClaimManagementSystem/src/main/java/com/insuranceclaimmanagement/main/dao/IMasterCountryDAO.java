package com.insuranceclaimmanagement.main.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.MasterCountryEntity;

@Repository
public interface IMasterCountryDAO extends JpaRepository<MasterCountryEntity, Integer> {
}