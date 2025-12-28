package com.insuranceclaimmanagement.main.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.MasterGenderEntity;

@Repository
public interface IMasterGenderDAO extends JpaRepository<MasterGenderEntity, Integer> {
}