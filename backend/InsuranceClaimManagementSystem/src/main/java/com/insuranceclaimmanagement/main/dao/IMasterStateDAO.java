package com.insuranceclaimmanagement.main.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.MasterStateEntity;

@Repository
public interface IMasterStateDAO extends JpaRepository<MasterStateEntity, Integer> {
    List<MasterStateEntity> findByCountry_CountryId(Integer countryId);
}